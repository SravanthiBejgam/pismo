package com.test.pismo.service;

import com.test.pismo.domain.account.Account;
import com.test.pismo.dto.AccountDtos.CreateAccountRequest;
import com.test.pismo.dto.AccountDtos.AccountResponse;
import com.test.pismo.error.BadRequestException;
import com.test.pismo.repo.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

  @Mock AccountRepository repo;
  @InjectMocks AccountService service;

  @Test
  void create_ok(){
    when(repo.existsByDocumentNumber("123")).thenReturn(false);
    Account saved = new Account();
    saved.setId(1L); saved.setDocumentNumber("123");
    when(repo.save(any(Account.class))).thenReturn(saved);

    AccountResponse res = service.create(new CreateAccountRequest("123"));
    assertEquals(1L, res.accountId());
    assertEquals("123", res.documentNumber());
  }

  @Test
  void create_duplicate(){
    when(repo.existsByDocumentNumber("dup")).thenReturn(true);
    assertThrows(BadRequestException.class, () -> service.create(new CreateAccountRequest("dup")));
  }
}
