package lv.bootcamp.banking.service;

import lombok.RequiredArgsConstructor;
import lv.bootcamp.banking.exception.InsufficientFundsException;
import lv.bootcamp.banking.model.Account;
import lv.bootcamp.banking.model.Transaction;
import lv.bootcamp.banking.model.TransactionType;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountService accountService;
    private final List<Transaction> transactions = new ArrayList<>();
    private Long nextTransactionId = 1L;

    public void transfer(Long fromId, Long toId, BigDecimal amount, String note) {
        validateTransfer(fromId, toId, amount);
        Account from = accountService.findById(fromId);
        Account to = accountService.findById(toId);

        if (from.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException (fromId);
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        LocalDateTime now = LocalDateTime.now();
        transactions.add(new Transaction(nextTransactionId++, fromId, TransactionType.TRANSFER_OUT, amount, now, note));
        transactions.add(new Transaction(nextTransactionId++, toId, TransactionType.TRANSFER_IN, amount, now, note));
    }

    private void validateTransfer(Long fromId, Long toId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
    }

    public List<Transaction> findByAccountId(Long accountId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction transaction : transactions) {
            if (transaction.getAccountId().equals(accountId)) {
                result.add(transaction);
            }
        }
        return result;
    }
}
