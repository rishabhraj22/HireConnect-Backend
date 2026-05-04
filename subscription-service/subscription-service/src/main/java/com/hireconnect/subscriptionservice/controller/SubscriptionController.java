package com.hireconnect.subscriptionservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.subscriptionservice.entity.Invoice;
import com.hireconnect.subscriptionservice.entity.Subscription;
import com.hireconnect.subscriptionservice.service.SubscriptionService;

@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin("*")
public class SubscriptionController {

    @Autowired
    private SubscriptionService service;

    // ============================
    // SUBSCRIBE (manual use)
    // ============================
    @PostMapping("/subscribe")
    public String subscribe(
            @RequestParam Integer recruiterId,
            @RequestParam String plan) {

        service.subscribe(recruiterId, plan);
        return "Subscription activated successfully 🎉";
    }

    // ============================
    // ACTIVATE (USED BY PAYMENT SERVICE)
    // ============================
    @PostMapping("/activate")
    public Map<String, Object> activatePlan(@RequestBody Map<String, String> data) {

        Integer recruiterId = Integer.parseInt(data.get("recruiterId"));
        String plan = data.get("plan");

        Subscription sub = service.subscribe(recruiterId, plan);

        return Map.of(
                "success", true,
                "message", "Subscription activated successfully 🎉",
                "subscriptionId", sub.getSubscriptionId()
        );
    }

    // ============================
    // RENEW
    // ============================
    @PutMapping("/renew/{id}")
    public Subscription renew(@PathVariable Integer id) {
        return service.renewSubscription(id);
    }

    // ============================
    // CANCEL
    // ============================
    @PutMapping("/cancel/{id}")
    public String cancel(@PathVariable Integer id) {
        return service.cancelSubscription(id);
    }

    // ============================
    // GET ALL SUBSCRIPTIONS
    // ============================
    @GetMapping("/recruiter/{id}")
    public List<Subscription> getByRecruiter(@PathVariable Integer id) {
        return service.getByRecruiter(id);
    }

    // ============================
    // 🔥 FIXED: GET ACTIVE (NO 404)
    // ============================
    @GetMapping("/active/{recruiterId}")
    public ResponseEntity<Subscription> getActive(@PathVariable Integer recruiterId) {

        return service.getByRecruiter(recruiterId)
                .stream()
                .filter(s -> "ACTIVE".equalsIgnoreCase(s.getStatus()))
                .filter(s -> s.getAmountPaid() > 0) // 🔥 VERY IMPORTANT
                .sorted((a, b) -> b.getStartDate().compareTo(a.getStartDate())) // latest first
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============================
    // GET INVOICES
    // ============================
    @GetMapping("/invoice/{id}")
    public List<Invoice> getInvoices(@PathVariable Integer id) {
        return service.getInvoices(id);
    }

    // ============================
    // DOWNLOAD INVOICE PDF
    // ============================
    @GetMapping("/invoice/download/{subscriptionId}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Integer subscriptionId) {

        byte[] pdf = service.generateInvoicePdf(subscriptionId);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=invoice.pdf")
                .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}