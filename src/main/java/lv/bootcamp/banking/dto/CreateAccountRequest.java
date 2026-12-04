package lv.bootcamp.banking.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {
    @NotBlank(message = "IBAN is required")
    private String iban;

    @NotBlank(message = "Owner name is required")
    private String ownerName;
}

