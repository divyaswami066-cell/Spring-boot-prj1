
package com.example.demo.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.BankAccountEntity;
import com.example.demo.Service.BankAccountService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping
    public BankAccountEntity addAccount(
            @RequestBody BankAccountEntity account) {
        return service.addAccount(account);
    }

    @GetMapping
    public List<BankAccountEntity> getAllAccounts() {
        return service.getAllAccounts();
    }

    @GetMapping("/{id}")
    public BankAccountEntity getAccountById(
            @PathVariable Integer id) {
        return service.getAccountById(id);
    }

    @PutMapping("/{id}")
    public BankAccountEntity updateAccount(
            @PathVariable Integer id,
            @RequestBody BankAccountEntity account) {
        return service.updateAccount(id, account);
    }

    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Integer id) {
        return service.deleteAccount(id);
    }

    @GetMapping("/number/{accountNumber}")
    public BankAccountEntity getByAccountNumber(
            @PathVariable String accountNumber) {
        return service.getByAccountNumber(accountNumber);
    }

    @GetMapping("/type/{accountType}")
    public List<BankAccountEntity> getByAccountType(
            @PathVariable String accountType) {
        return service.getByAccountType(accountType);
    }

    @PutMapping("/{id}/deposit")
    public BankAccountEntity deposit(
            @PathVariable Integer id,
            @RequestBody BigDecimal amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw")
    public BankAccountEntity withdraw(
            @PathVariable Integer id,
            @RequestBody BigDecimal amount) {
        return service.withdraw(id, amount);
    }
}
