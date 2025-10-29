
public class Payment {
    public double amount;
    public String currency;
    public String status;

    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
    }

    public void processPayment() {
        System.out.println("Processing generic payment...");

    }
    public void generateRecepit(){
        System.out.println("Recepit for amount  X currency Y");
    }
    public void marksAsCompleted(){
        status= "COMPLETED";
        System.out.println("Payment marked as completed");
    }
}

