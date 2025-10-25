package com.test.pismo.repo;

import com.test.pismo.domain.account.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
  boolean existsByDocumentNumber(String documentNumber);
}
