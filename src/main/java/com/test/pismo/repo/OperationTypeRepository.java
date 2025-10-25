package com.test.pismo.repo;

import com.test.pismo.domain.operation.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationTypeRepository extends JpaRepository<OperationType, Short> { }
