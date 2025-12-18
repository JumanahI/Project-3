package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }

    public void addAccount(Integer customer_id, Account account) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        account.setCustomer(customer);
        account.setIsActive(false);
        accountRepository.save(account);
    }

    public void updateAccount(Integer customer_id, Integer account_id, Account account) {
        Account oldAccount = validateOwnership(customer_id, account_id);
        oldAccount.setBalance(account.getBalance());
        accountRepository.save(oldAccount);
    }

    public void deleteAccount(Integer customer_id, Integer account_id) {
        Account account = validateOwnership(customer_id, account_id);
        accountRepository.delete(account);
    }

    public void activateAccount(Integer customer_id, Integer account_id) {
        Account account = validateOwnership(customer_id, account_id);
        if(account.getIsActive()){
            throw new ApiException("Account is already active");
        }
        account.setIsActive(true);
        accountRepository.save(account);
    }

    public Account viewAccountDetails(Integer customer_id, Integer account_id) {
        return validateOwnership(customer_id, account_id);
    }

    public List<Account> getMyAccounts(Integer customer_id) {
        return accountRepository.findAccountsByCustomerId(customer_id);
    }


    public void deposit(Integer customer_id, Integer account_id,Integer amount) {
        Account account = validateOwnership(customer_id, account_id);
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    public void withdraw(Integer customer_id, Integer account_id,Integer amount) {
        Account account = validateOwnership(customer_id, account_id);
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    public void transferFunds(Integer customer_id, Integer accountOne_id,Integer accountTwo_id,Integer amount){
        Account accountOne = validateOwnership(customer_id, accountOne_id);
        Account accountTwo = accountRepository.findAccountsById(accountTwo_id);
        if(amount> accountOne.getBalance()){
            throw new ApiException("Insufficient funds");
        }
        if (accountTwo == null) {
            throw new ApiException("Target account not found");
        }

        if (!accountTwo.getIsActive()) {
            throw new ApiException("Target account is blocked");
        }

        accountOne.setBalance(accountOne.getBalance() - amount);
        accountTwo.setBalance(accountTwo.getBalance()+ amount);
        accountRepository.save(accountOne);
        accountRepository.save(accountTwo);
    }

    public void blockAccount(Integer customer_id, Integer account_id) {
        Account account = validateOwnership(customer_id, account_id);
        account.setIsActive(false);
        accountRepository.save(account);
    }

    private Account validateOwnership(Integer customer_id, Integer account_id) {

        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        Account account = accountRepository.findAccountsById(account_id);
        if (account == null) {
            throw new ApiException("Account not found");
        }

        if (!account.getCustomer().getId().equals(customer_id)) {
            throw new ApiException("Customer not authorized for this account");
        }

        return account;
    }
}
