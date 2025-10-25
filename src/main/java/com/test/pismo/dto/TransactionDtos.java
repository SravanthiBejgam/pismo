package com.test.pismo.dto;

import com.test.pismo.domain.transaction.Transaction;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionDtos {
  public record CreateTransactionRequest(
      @NotNull @JsonProperty("account_id") Long accountId,
      @NotNull @JsonProperty("operation_type_id") Short operationTypeId,
      @NotNull @DecimalMin(value="-999999999999999.99") @DecimalMax("999999999999999.99")
      BigDecimal amount){}

  public record TransactionResponse(
      @JsonProperty("transaction_id") Long transactionId,
      @JsonProperty("account_id") Long accountId,
      @JsonProperty("operation_type_id") Short operationTypeId,
      @JsonProperty("amount") BigDecimal amount,
      @JsonProperty("event_date") LocalDateTime eventDate){
    public static TransactionResponse of(Transaction t){
      return new TransactionResponse(t.getId(), t.getAccount().getId(), t.getOperationType().getId(), t.getAmount(), t.getEventDate());
    }
  }
}
