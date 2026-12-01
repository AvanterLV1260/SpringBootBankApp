package lv.bootcamp.banking.service;

import lv.bootcamp.banking.exception.AccountNotFoundException;
import lv.bootcamp.banking.model.Account;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

    private final Map<Long, Account> accounts = new HashMap<>();
    private Long nextId = 1L;

    public Account createAccount(String ownerName, String iban) {
        Account account = new Account(nextId, iban, ownerName, BigDecimal.ZERO);
        accounts.put(nextId, account);
        nextId++;
        return account;
    }

    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }

    public Account findById(Long id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException(id);
        }
        return account;
    }

    public Account deposit(Long id, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        Account account = findById(id);
        account.setBalance(account.getBalance().add(amount));
        return account;
    }
}
