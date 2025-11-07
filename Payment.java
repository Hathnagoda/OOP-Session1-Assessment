
public abstract class Payment implements Payable {
    public double amount;
    public String currency;
    public String status;
    public String referenceId;

    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
        this.referenceId = "TXN" + (int) (Math.random() * 10000);
    }

    public void processPayment() {}

    public void generateRecepit() {
        System.out.println("Receipt for amount " + amount + " " + currency);
        System.out.println("Status: " + status);
        System.out.println("Reference ID: " + getReference());
    }

    public void marksAsCompleted(){
        status= "COMPLETED";
        System.out.println("Payment marked as completed");
    }
    @Override
    public String getReference() {
        return referenceId;
    }
}

