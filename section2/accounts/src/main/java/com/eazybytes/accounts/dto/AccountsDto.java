package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Account information"
)
public class AccountsDto {
    @Schema(description = "Account ID of Eazy Bank account")
    private Long id;

    @Schema(description = "Account type of Eazy Bank account", example = "Savings")
    @NotEmpty(message = "AccountType can not be a null or empty")
    private String accountType;

    @Schema(description = "Eazy Bank branch address")
    @NotEmpty(message = "BranchAddress can not be a null or empty")
    private String branchAddress;
}
