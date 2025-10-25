package com.test.pismo.web;

import com.test.pismo.service.TransactionService;
import com.test.pismo.dto.TransactionDtos;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@Tag(name = "Transactions")
public class TransactionController {
  private final TransactionService service;

  @Operation(summary = "Create transaction")
  @PostMapping
  public TransactionDtos.TransactionResponse create(@Valid @RequestBody TransactionDtos.CreateTransactionRequest req){
    return service.create(req);
  }
}
