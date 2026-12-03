package lv.bootcamp.banking.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lv.bootcamp.banking.dto.AccountResponse;
import lv.bootcamp.banking.dto.CreateAccountRequest;
import lv.bootcamp.banking.dto.DepositRequest;
import lv.bootcamp.banking.dto.TransactionResponse;
import lv.bootcamp.banking.model.Account;
import lv.bootcamp.banking.model.Transaction;
import lv.bootcamp.banking.service.AccountService;
import lv.bootcamp.banking.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final TransferService transferService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest request) {
        Account account = accountService.createAccount(request.getOwnerName(), request.getIban());
        return new AccountResponse(account.getId(), account.getIban(), account.getOwnerName(), account.getBalance());
    }
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse getAccount(@PathVariable Long id) {
        Account account = accountService.findById(id);
        return new AccountResponse(account.getId(), account.getIban(), account.getOwnerName(), account.getBalance());
    }
    @PostMapping("/{id}/deposit")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse deposit(@PathVariable Long id, @Valid @RequestBody DepositRequest request) {
        Account account = accountService.deposit(id, request.getAmount());
        return new AccountResponse(account.getId(), account.getIban(), account.getOwnerName(), account.getBalance());
    }
    @GetMapping("/{id}/transactions")
    @ResponseStatus(HttpStatus.OK)
    public List<TransactionResponse> getTransactions(@PathVariable Long id) {
        accountService.findById(id);
        List<Transaction> transactions = transferService.findByAccountId(id);
        List<TransactionResponse> result = new ArrayList<>();
        for (Transaction t : transactions) {
            result.add(new TransactionResponse(t.getId(), t.getAccountId(), t.getType(), t.getAmount(), t.getNote(), t.getCreatedAt()));
        }
        return result;
    }
}
