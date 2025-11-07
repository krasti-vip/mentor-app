package ru.mentor.app.dto.vault;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VaultDto {

    private String username;

    private String password;

    private String pkiMount;

    private String kvMount;
}
