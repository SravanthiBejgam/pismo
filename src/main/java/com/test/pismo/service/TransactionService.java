package com.test.pismo.service;

import com.test.pismo.domain.transaction.Transaction;
import com.test.pismo.error.BadRequestException;
import com.test.pismo.repo.AccountRepository;
import com.test.pismo.repo.OperationTypeRepository;
import com.test.pismo.repo.TransactionRepository;
import com.test.pismo.dto.TransactionDtos;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor @Slf4j
public class TransactionService {
  private final TransactionRepository txRepo;
  private final AccountRepository accountRepo;
  private final OperationTypeRepository opRepo;

  @Transactional
  public TransactionDtos.TransactionResponse create(TransactionDtos.CreateTransactionRequest req){
    var account = accountRepo.findById(req.accountId())
        .orElseThrow(() -> new BadRequestException("invalid account_id"));
    var op = opRepo.findById(req.operationTypeId())
        .orElseThrow(() -> new BadRequestException("invalid operation_type_id"));

    Transaction tx = new Transaction();
    tx.setAccount(account);
    tx.setOperationType(op);
    tx.setAmount(req.amount());

    var saved = txRepo.save(tx);
    log.info("Created transaction id={} for account={} op={} amount={}",
        saved.getId(), account.getId(), op.getId(), req.amount());
    return TransactionDtos.TransactionResponse.of(saved);
  }
}
