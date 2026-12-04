package lv.bootcamp.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lv.bootcamp.banking.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@AllArgsConstructor
public class TransactionResponse {
    private Long id;
    private Long accountId;
    private TransactionType type;
    private BigDecimal amount;
    private String note;
    private LocalDateTime createdAt;
}
