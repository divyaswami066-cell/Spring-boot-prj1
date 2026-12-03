
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.BankAccountEntity;
import com.example.demo.Repository.BankAccountRepository;

@Repository
public class BankAccountDAO {

    private final BankAccountRepository repository;

    public BankAccountDAO(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccountEntity save(BankAccountEntity account) {
        return repository.save(account);
    }

    public List<BankAccountEntity> findAll() {
        return repository.findAll();
    }

    public BankAccountEntity findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public BankAccountEntity findByAccountNumber(String number) {
        return repository.findByAccountNumber(number).orElse(null);
    }

    public boolean existsByAccountNumber(String number) {
        return repository.existsByAccountNumber(number);
    }

    public List<BankAccountEntity> findByAccountType(String type) {
        return repository.findByAccountTypeIgnoreCase(type);
    }
}
