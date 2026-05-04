package com.hireconnect.subscriptionservice.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hireconnect.subscriptionservice.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

    List<Invoice> findBySubscriptionId(Integer subscriptionId);
}