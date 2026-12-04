package lv.bootcamp.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
@Getter
@AllArgsConstructor
public class AccountResponse {
    private Long id;
    private String iban;
    private String ownerName;
    private BigDecimal balance;
}
