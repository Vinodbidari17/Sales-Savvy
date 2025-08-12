package sales.savvy.controller;

import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:5173") // allow React app to access
public class PaymentController {

    private final String RAZORPAY_KEY_ID = "rzp_test_UCbeCXzNEAYfvU"; // 🔁 Replace
    private final String RAZORPAY_KEY_SECRET = "kCrUCXIRqbolJah1aGLwEJA3";   // 🔁 Replace

    @PostMapping("/create-order")
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> data) throws RazorpayException {
        int amount = (int) data.get("amount"); // e.g., 500 for ₹500

        RazorpayClient client = new RazorpayClient(RAZORPAY_KEY_ID, RAZORPAY_KEY_SECRET);

        JSONObject options = new JSONObject();
        options.put("amount", amount * 100); // Razorpay uses paise
        options.put("currency", "INR");
        options.put("receipt", UUID.randomUUID().toString());

        Order order = client.orders.create(options);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", order.get("id"));
        response.put("amount", order.get("amount"));
        response.put("currency", order.get("currency"));
        response.put("key", RAZORPAY_KEY_ID);
        return response;
    }
}
