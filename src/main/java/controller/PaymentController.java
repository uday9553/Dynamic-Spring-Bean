package controller;

import dto.PaymentRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.impl.PaypalPaymentService;
import service.impl.PhonePayService;
import service.impl.RazorpayPaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    public static final String PAYPAL = "paypal";
    public static final String RAZORPAY = "razorpay";
    public static final String STRIPE = "phonepay";

    private final PaypalPaymentService paypalPaymentService;
    private final RazorpayPaymentService razorpayPaymentService;
    private final PhonePayService phonePayService;

    public PaymentController(PaypalPaymentService paypalPaymentService,
                             RazorpayPaymentService razorpayPaymentService,
                             PhonePayService phonePayService) {
        this.paypalPaymentService = paypalPaymentService;
        this.razorpayPaymentService = razorpayPaymentService;
        this.phonePayService = phonePayService;
    }

    @PostMapping("/pay")
    public String pay(@RequestBody PaymentRequest paymentRequest) {

        String amount = paymentRequest.getAmount();
        String paymentType = paymentRequest.getPaymentType();
        String sender = paymentRequest.getSender();
        String receiver = paymentRequest.getReceiver();

        return switch (paymentType.toLowerCase()) {
            case PAYPAL ->
                    paypalPaymentService.pay(amount, paymentType, sender, receiver);
            case RAZORPAY ->
                    razorpayPaymentService.pay(amount, paymentType, sender, receiver);
            case STRIPE ->
                    phonePayService.pay(amount, paymentType, sender, receiver);
            default ->
                    throw new IllegalArgumentException("Unsupported payment mode: " + paymentType);
        };
    }
}