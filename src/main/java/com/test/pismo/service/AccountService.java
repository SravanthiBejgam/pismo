package com.test.pismo.service;

import com.test.pismo.domain.account.Account;
import com.test.pismo.error.BadRequestException;
import com.test.pismo.error.NotFoundException;
import com.test.pismo.repo.AccountRepository;
import com.test.pismo.dto.AccountDtos;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor @Slf4j
public class AccountService {
  private final AccountRepository accountRepo;

  @Transactional
  public AccountDtos.AccountResponse create(AccountDtos.CreateAccountRequest req){
    if (accountRepo.existsByDocumentNumber(req.documentNumber())){
      throw new BadRequestException("document_number already exists");
    }
    Account acc = new Account();
    acc.setDocumentNumber(req.documentNumber());
    Account saved = accountRepo.save(acc);
    log.info("Created account id={} doc={}", saved.getId(), saved.getDocumentNumber());
    return AccountDtos.AccountResponse.of(saved);
  }

  @Transactional(readOnly = true)
  public AccountDtos.AccountResponse get(Long id){
    Account acc = accountRepo.findById(id).orElseThrow(() -> new NotFoundException("account not found"));
    return AccountDtos.AccountResponse.of(acc);
  }
}
