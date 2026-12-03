
package com.example.demo.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DAO.BankAccountDAO;
import com.example.demo.Model.BankAccountEntity;

@Service
public class BankAccountService {

    private final BankAccountDAO dao;

    private static final Set<String> ACCOUNT_TYPES =
            Set.of("SAVINGS", "CURRENT");

    private static final Set<String> STATUSES =
            Set.of("ACTIVE", "INACTIVE");

    public BankAccountService(BankAccountDAO dao) {
        this.dao = dao;
    }

    public BankAccountEntity addAccount(BankAccountEntity account) {
        validateAccount(account);

        if (dao.existsByAccountNumber(account.getAccountNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Account number already exists");
        }

        validateAccountType(account.getAccountType());
        validateStatus(account.getAccountStatus());

        account.setId(null);
        account.setAccountType(account.getAccountType().toUpperCase());
        account.setAccountStatus(account.getAccountStatus().toUpperCase());

        return dao.save(account);
    }

    public List<BankAccountEntity> getAllAccounts() {
        return dao.findAll();
    }

    public BankAccountEntity getAccountById(Integer id) {
        BankAccountEntity account = dao.findById(id);

        if (account == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Bank account not found");
        }

        return account;
    }

    public BankAccountEntity updateAccount(
            Integer id, BankAccountEntity newAccount) {

        BankAccountEntity existing = getAccountById(id);

        validateAccount(newAccount);
        validateAccountType(newAccount.getAccountType());
        validateStatus(newAccount.getAccountStatus());

        BankAccountEntity sameNumber =
                dao.findByAccountNumber(newAccount.getAccountNumber());

        if (sameNumber != null && !sameNumber.getId().equals(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Account number already exists");
        }

        existing.setAccountHolderName(
                newAccount.getAccountHolderName());
        existing.setAccountNumber(newAccount.getAccountNumber());
        existing.setAccountType(
                newAccount.getAccountType().toUpperCase());
        existing.setBranchName(newAccount.getBranchName());
        existing.setBalance(newAccount.getBalance());
        existing.setPhoneNumber(newAccount.getPhoneNumber());
        existing.setAccountStatus(
                newAccount.getAccountStatus().toUpperCase());

        return dao.save(existing);
    }

    public String deleteAccount(Integer id) {
        getAccountById(id);
        dao.deleteById(id);
        return "Bank account deleted successfully";
    }

    public BankAccountEntity getByAccountNumber(String number) {
        BankAccountEntity account = dao.findByAccountNumber(number);

        if (account == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Bank account not found");
        }

        return account;
    }

    public List<BankAccountEntity> getByAccountType(String type) {
        validateAccountType(type);
        return dao.findByAccountType(type.toUpperCase());
    }

    @Transactional
    public BankAccountEntity deposit(Integer id, BigDecimal amount) {
        BankAccountEntity account = getAccountById(id);

        checkActive(account);
        validateAmount(amount);

        account.setBalance(account.getBalance().add(amount));

        return dao.save(account);
    }

    @Transactional
    public BankAccountEntity withdraw(Integer id, BigDecimal amount) {
        BankAccountEntity account = getAccountById(id);

        checkActive(account);
        validateAmount(amount);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient account balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        return dao.save(account);
    }

    private void validateAccount(BankAccountEntity account) {
        if (account == null
                || account.getAccountHolderName() == null
                || account.getAccountHolderName().isBlank()
                || account.getAccountNumber() == null
                || account.getAccountNumber().isBlank()
                || account.getAccountType() == null
                || account.getAccountType().isBlank()
                || account.getBranchName() == null
                || account.getBranchName().isBlank()
                || account.getPhoneNumber() == null
                || account.getPhoneNumber().isBlank()
                || account.getAccountStatus() == null
                || account.getAccountStatus().isBlank()
                || account.getBalance() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All account fields are required");
        }

        if (account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Balance cannot be negative");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.scale() > 2) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be positive and have at most two decimal places");
        }
    }

    private void checkActive(BankAccountEntity account) {
        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Transactions are not allowed on inactive accounts");
        }
    }

    private void validateAccountType(String type) {
        if (type == null
                || !ACCOUNT_TYPES.contains(type.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account type must be SAVINGS or CURRENT");
        }
    }

    private void validateStatus(String status) {
        if (status == null
                || !STATUSES.contains(status.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account status must be ACTIVE or INACTIVE");
        }
    }
}
