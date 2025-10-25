package com.test.pismo.dto;

import com.test.pismo.domain.account.Account;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AccountDtos {
  public record CreateAccountRequest(
      @NotBlank @Size(max=32) @JsonProperty("document_number") String documentNumber){}

  public record AccountResponse(
      @JsonProperty("account_id") Long accountId,
      @JsonProperty("document_number") String documentNumber){
    public static AccountResponse of(Account a){
      return new AccountResponse(a.getId(), a.getDocumentNumber());
    }
  }
}
