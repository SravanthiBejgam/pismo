package com.test.pismo.domain.operation;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "operation_types")
@Getter @Setter @NoArgsConstructor
public class OperationType {
  @Id @Column(name = "operation_type_id")
  private Short id;

  @Column(nullable = false, unique = true)
  private String description;
}
