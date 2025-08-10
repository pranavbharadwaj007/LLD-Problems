package domain;

import java.time.LocalDateTime;
import java.util.UUID;

import domain.Payment.PaymentStatus;

public class Receipt {

    private UUID receiptId;
    private double price;
    private UUID ticketId; 
    private LocalDateTime exitTime;
    private PaymentStatus paymentStatus;
    public Receipt(UUID receiptId, double price) {
        this.receiptId=UUID.randomUUID();
        this.receiptId = receiptId;
        this.price = price;
        this.exitTime=LocalDateTime.now();
        this.paymentStatus=PaymentStatus.PENDING;
    }
    public UUID getReceiptId() {
        return receiptId;
    }
    public void setReceiptId(UUID receiptId) {
        this.receiptId = receiptId;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public UUID getTicketId() {
        return ticketId;
    }
    public void setTicketId(UUID ticketId) {
        this.ticketId = ticketId;
    }
    public LocalDateTime getExitTime() {
        return exitTime;
    }
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    @Override
    public String toString() {
        return "Receipt [receiptId=" + receiptId + ", price=" + price + ", ticketId=" + ticketId + ", exitTime="
                + exitTime + ", paymentStatus=" + paymentStatus + "]";
    }


    
}