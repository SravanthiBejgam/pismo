package com.test.pismo.web;

import com.test.pismo.dto.AccountDtos.CreateAccountRequest;
import com.test.pismo.dto.AccountDtos.AccountResponse;
import com.test.pismo.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts")
public class AccountController {
  private final AccountService service;

  @Operation(summary = "Create account")
  @PostMapping
  public AccountResponse create(@Valid @RequestBody CreateAccountRequest req){
    return service.create(req);
  }

  @Operation(summary = "Get account by id")
  @GetMapping("/{accountId}")
  public AccountResponse get(@PathVariable("accountId") Long accountId) {
    return service.get(accountId);
  }
}
