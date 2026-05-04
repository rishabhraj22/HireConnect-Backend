package com.hireconnect.subscriptionservice.serviceImpl;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireconnect.subscriptionservice.entity.Invoice;
import com.hireconnect.subscriptionservice.entity.Subscription;
import com.hireconnect.subscriptionservice.repository.InvoiceRepository;
import com.hireconnect.subscriptionservice.repository.SubscriptionRepository;
import com.hireconnect.subscriptionservice.service.SubscriptionService;

import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    @Autowired
    private SubscriptionRepository subscriptionRepo;

    @Autowired
    private InvoiceRepository invoiceRepo;

    @Override
    public Subscription subscribe(Integer recruiterId, String plan) {

        System.out.println("🔥 SUBSCRIBE START");
        System.out.println("RecruiterId: " + recruiterId);
        System.out.println("Plan: " + plan);

        double amount = getPlanAmount(plan);

        Subscription sub = new Subscription();
        sub.setRecruiterId(recruiterId);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusMonths(1));
        sub.setStatus("ACTIVE");
        sub.setAmountPaid(amount);

        Subscription saved = subscriptionRepo.save(sub);

        System.out.println("✅ Subscription saved: " + saved.getSubscriptionId());

        generateInvoice(saved);

        return saved;
    }

    @Override
    public Subscription renewSubscription(Integer id) {

        Subscription sub = subscriptionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setEndDate(sub.getEndDate().plusMonths(1));
        sub.setStatus("ACTIVE");

        Subscription updated = subscriptionRepo.save(sub);

        generateInvoice(updated);

        return updated;
    }

    @Override
    public String cancelSubscription(Integer id) {

        Subscription sub = subscriptionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setStatus("CANCELLED");
        subscriptionRepo.save(sub);

        return "Subscription Cancelled";
    }


    @Override
    public List<Subscription> getByRecruiter(Integer recruiterId) {
        return subscriptionRepo.findByRecruiterId(recruiterId);
    }

    @Override
    public List<Invoice> getInvoices(Integer subscriptionId) {
        return invoiceRepo.findBySubscriptionId(subscriptionId);
    }

    private void generateInvoice(Subscription sub) {

        Invoice invoice = new Invoice();

        invoice.setSubscriptionId(sub.getSubscriptionId());
        invoice.setAmount(sub.getAmountPaid());
        invoice.setPaymentDate(LocalDateTime.now());
        invoice.setPaymentMode("UPI");
        invoice.setTransactionId("TXN" + System.currentTimeMillis());

        invoiceRepo.save(invoice);
    }


    @Override
    public byte[] generateInvoicePdf(Integer subscriptionId) {

        System.out.println("📄 Generating PDF for subscription: " + subscriptionId);

        Subscription sub = subscriptionRepo.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        Invoice invoice = invoiceRepo.findBySubscriptionId(subscriptionId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("HireConnect Invoice")
                    .setBold()
                    .setFontSize(18));

            document.add(new Paragraph("-----------------------------------"));

            document.add(new Paragraph("Invoice ID: " + invoice.getInvoiceId()));
            document.add(new Paragraph("Subscription ID: " + sub.getSubscriptionId()));
            document.add(new Paragraph("Recruiter ID: " + sub.getRecruiterId()));
            document.add(new Paragraph("Plan: " + sub.getPlan()));
            document.add(new Paragraph("Amount Paid: ₹" + invoice.getAmount()));
            document.add(new Paragraph("Payment Date: " + invoice.getPaymentDate()));
            document.add(new Paragraph("Transaction ID: " + invoice.getTransactionId()));
            document.add(new Paragraph("Payment Mode: " + invoice.getPaymentMode()));

            document.add(new Paragraph("-----------------------------------"));
            document.add(new Paragraph("Thank you for using HireConnect!"));

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error generating invoice PDF");
        }

        return baos.toByteArray();
    }

    private double getPlanAmount(String plan) {

        if (plan.equalsIgnoreCase("Starter")) return 999;
        if (plan.equalsIgnoreCase("Premium")) return 2999;
        if (plan.equalsIgnoreCase("Elite")) return 5999;

        throw new RuntimeException("Invalid plan: " + plan);
    }
}