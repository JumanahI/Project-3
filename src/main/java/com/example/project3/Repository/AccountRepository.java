package com.example.project3.Repository;

import com.example.project3.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account,Integer> {

    Account findAccountsById(Integer id);
    List<Account> findAccountsByCustomerId(Integer customer_id);
}
