
package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.BankAccountEntity;

public interface BankAccountRepository
        extends JpaRepository<BankAccountEntity, Integer> {

    Optional<BankAccountEntity> findByAccountNumber(
            String accountNumber);

    boolean existsByAccountNumber(String accountNumber);

    List<BankAccountEntity> findByAccountTypeIgnoreCase(
            String accountType);
}
