package lv.bootcamp.banking.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lv.bootcamp.banking.dto.AccountResponse;
import lv.bootcamp.banking.dto.TransferRequest;
import lv.bootcamp.banking.model.Account;
import lv.bootcamp.banking.service.AccountService;
import lv.bootcamp.banking.service.TransferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;
    private final AccountService accountService;

    @PostMapping
    public AccountResponse transfer(@Valid @RequestBody TransferRequest request) {
        transferService.transfer(request.getFromAccountId(), request.getToAccountId(), request.getAmount(),
                request.getNote());
        Account from = accountService.findById(request.getFromAccountId());
        return new AccountResponse(from.getId(), from.getIban(), from.getOwnerName(), from.getBalance());
    }
}
