package service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import service.PaymentService;

@Service("phonepay")
@Slf4j
public class PhonePayService implements PaymentService {

    @Override
    public String pay(String amount, String mode, String sender, String receiver) {
        log.info("Processing payment with Razorpay: amount={}, mode={}, sender={}, receiver={}", amount, mode, sender, receiver);
        return "paid with razorpay " + amount + " from " + sender + " to " + receiver + " using mode " + mode;
    }
}