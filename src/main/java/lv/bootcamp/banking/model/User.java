package lv.bootcamp.banking.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class User {
    private Long id;
    private String username;
    private String passwordHash;
    private Role role;
}
