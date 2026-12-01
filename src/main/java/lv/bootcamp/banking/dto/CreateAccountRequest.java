package lv.bootcamp.banking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {
    private String iban;
    private String ownerName;
}

