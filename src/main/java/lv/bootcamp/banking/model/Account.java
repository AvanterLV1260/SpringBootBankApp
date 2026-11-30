package lv.bootcamp.banking.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class Account {
    private Long id;
    private String iban;
    private String ownerName;
    private BigDecimal balance;
}
