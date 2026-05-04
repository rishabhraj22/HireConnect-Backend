package com.hireconnect.subscriptionservice.service;

import java.util.List;
import com.hireconnect.subscriptionservice.entity.Subscription;
import com.hireconnect.subscriptionservice.entity.Invoice;

public interface SubscriptionService {

    Subscription subscribe(Integer recruiterId, String plan);

    Subscription renewSubscription(Integer id);

    String cancelSubscription(Integer id);

    List<Subscription> getByRecruiter(Integer recruiterId);

    List<Invoice> getInvoices(Integer subscriptionId);
    
    byte[] generateInvoicePdf(Integer subscriptionId);
}