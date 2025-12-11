package dto;

public class PaymentRequest {
    private String amount;
    private String paymentType;
    private String sender;
    private String receiver;

    public PaymentRequest(String amount, String paymentType, String sender, String receiver) {
        this.amount = amount;
        this.paymentType = paymentType;
        this.sender = sender;
        this.receiver = receiver;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
}