package com.test.pismo.domain.transaction;

import com.test.pismo.domain.account.Account;
import com.test.pismo.domain.operation.OperationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "transactions")
@Getter @Setter @NoArgsConstructor
public class Transaction {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "transaction_id")
  private Long id;

  @ManyToOne(optional=false) @JoinColumn(name = "account_id")
  private Account account;

  @ManyToOne(optional=false) @JoinColumn(name = "operation_type_id")
  private OperationType operationType;

  @Column(nullable=false, precision=18, scale=2)
  private BigDecimal amount;

  @Column(name="event_date", nullable=false)
  private LocalDateTime eventDate = LocalDateTime.now();
}
