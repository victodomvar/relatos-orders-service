package com.relatosdepapel.ordersservice.repository;

import com.relatosdepapel.ordersservice.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
}
