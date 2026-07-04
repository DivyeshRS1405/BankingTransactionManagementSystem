package com.bank.service;

import java.util.List;

import com.bank.entity.Account;

public interface AccountService {

    Account createAccount(Account account);

    List<Account> getAllAccounts();

    Account getAccountById(Long id);

    Account getAccountByNumber(String accountNumber);

    Account updateAccount(Long id, Account account);

    void deleteAccount(Long id);

}