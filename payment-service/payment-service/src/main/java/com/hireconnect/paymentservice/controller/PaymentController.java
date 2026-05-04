package com.hireconnect.paymentservice.controller;

import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.hireconnect.paymentservice.client.SubscriptionClient;
import com.hireconnect.paymentservice.util.Utils;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/payment")
@CrossOrigin("*")
public class PaymentController {

    @Value("${razorpay.key}")
    private String key;

    @Value("${razorpay.secret}")
    private String secret;

    @Autowired
    private SubscriptionClient subscriptionClient;

    // ✅ TEST API
    @GetMapping("/test")
    public String test() {
        return "Payment Service is working 🚀";
    }

    // ✅ CREATE ORDER
    @PostMapping("/create-order")
    public Map<String, Object> createOrder(@RequestParam int amount) {

        try {
            System.out.println("Creating order for amount: " + amount);
            System.out.println("Key: " + key);
            System.out.println("Secret: " + secret);

            RazorpayClient razorpay = new RazorpayClient(key, secret);

            JSONObject options = new JSONObject();
            options.put("amount", amount * 100);
            options.put("currency", "INR");
            options.put("receipt", "txn_" + System.currentTimeMillis());

            Order order = razorpay.orders.create(options);

            Map<String, Object> response = new HashMap<>();
            response.put("id", order.get("id"));
            response.put("amount", order.get("amount"));
            response.put("currency", order.get("currency"));

            return response;

        } catch (Exception e) {
            System.err.println("🔥 ORDER CREATION ERROR:");
            e.printStackTrace();

            throw new RuntimeException("Order creation failed ❌");
        }
    }

    // ✅ VERIFY PAYMENT
    @PostMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyPayment(@RequestBody Map<String, String> data) {
        Map<String, Object> res = new HashMap<>();
        try {
            String orderId = data.get("razorpay_order_id");
            String paymentId = data.get("razorpay_payment_id");
            String signature = data.get("razorpay_signature");

            String recruiterIdStr = data.get("recruiterId");
            String plan = data.get("plan");

            String payload = orderId + "|" + paymentId;

            boolean isValid = Utils.verifySignature(payload, signature, secret);

            if (!isValid) {
                res.put("success", false);
                res.put("message", "Payment verification failed");
                return ResponseEntity.ok(res); // still 200
            }

            Integer recruiterId = Integer.parseInt(recruiterIdStr);

            String subRes = subscriptionClient.activatePlan(recruiterId, plan);

            res.put("success", true);
            res.put("message", "Payment verified & subscription activated");
            res.put("subscriptionResponse", subRes);

            return ResponseEntity.ok(res);

        } catch (Exception e) {
            e.printStackTrace();
            res.put("success", false);
            res.put("message", "Internal error during verification");
            return ResponseEntity.ok(res); // return 200 to avoid axios catch
        }
    }
}