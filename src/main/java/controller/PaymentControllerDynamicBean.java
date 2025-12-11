package controller;

import dto.PaymentRequest;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.PaymentService;

@RestController
@RequestMapping("/payment/dynamic")
public class PaymentControllerDynamicBean {


    private final Map<String, PaymentService> paymentServicesMap;

    public PaymentControllerDynamicBean(Map<String, PaymentService> paymentServicesMap) {
        this.paymentServicesMap = paymentServicesMap;
    }
    // key                      value
    // paypalPaymentService- PaypalPaymentService
    // paypal - PaypalPaymentService
    // razorpayPaymentService- RazorpayPaymentService
    // razorpay - RazorpayPaymentService
    // stripePaymentService- StripePaymentService
    // stripe - StripePaymentService

    @PostMapping("/pay/v2")
    public String pay(@RequestBody PaymentRequest paymentRequest) {

        String paymentType = paymentRequest.getPaymentType().toLowerCase();

        PaymentService service = paymentServicesMap.get(paymentType);

        if (service == null) {
            throw new IllegalArgumentException("Unsupported payment mode: " + paymentType);
        }
        return service.pay(
                paymentRequest.getAmount(),
                paymentType,
                paymentRequest.getSender(),
                paymentRequest.getReceiver()
        );

    }
}