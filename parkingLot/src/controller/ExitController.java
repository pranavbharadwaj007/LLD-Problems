package controller;
import java.util.Optional;
import java.util.UUID;

import domain.Ticket;
import services.PaymentService;
import services.PricingService;
import services.ReceiptService;
import services.SlothService;
import services.TicketService;
public class ExitController {
    PaymentService paymentService;
    PricingService pricingService;
    ReceiptService receiptService;
    SlothService slothService;
    TicketService ticketService;

    public ExitController(PaymentService paymentService, PricingService pricingService, ReceiptService receiptService, SlothService slothService, TicketService ticketService){
        this.slothService=slothService;
        this.paymentService=paymentService;
        this.pricingService=pricingService;
        this.receiptService=receiptService;
        this.ticketService=ticketService;
    }
    public ExitResult exitVehicle(UUID ticketId){
        ExitResult exitResult=null;
        // find out if ticket is there or not
        Optional<Ticket> tk=ticketService.getTicket(ticketId);
        if(tk.isEmpty()){
            System.out.println("Ticket not there in db check again ⛔️ ");
        }
        return exitResult;
    }
    public class ExitResult{
        private  String message;
        private  UUID reciptId;
        private  Integer fare;
        private  boolean isSuccess;
        
        public ExitResult(String message, UUID reciptId, Integer fare, boolean isSuccess) {
            this.message = message;
            this.reciptId = reciptId;
            this.fare = fare;
            this.isSuccess = isSuccess;
        }
        public String getMessage() {
            return message;
        }
        public void setMessage(String message) {
            this.message = message;
        }
        public UUID getReciptId() {
            return reciptId;
        }
        public void setReciptId(UUID reciptId) {
            this.reciptId = reciptId;
        }
        public Integer getFare() {
            return fare;
        }
        public void setFare(Integer fare) {
            this.fare = fare;
        }
        public boolean isSuccess() {
            return isSuccess;
        }
        public void setSuccess(boolean isSuccess) {
            this.isSuccess = isSuccess;
        }
        @Override
        public String toString() {
            return "ExitResult [message=" + message + ", reciptId=" + reciptId + ", fare=" + fare + ", isSuccess="
                    + isSuccess + "]";
        }
        
    }
}
