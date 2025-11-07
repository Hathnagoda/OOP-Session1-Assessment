public class CashOnDelivery extends Payment {
    public String deliveryAddess;

    public CashOnDelivery(double amount, String currency, String deliveryAddess) {
        super(amount, currency);
        this.deliveryAddess = deliveryAddess;
    }

    @Override
    public void processPayment() {
        System.out.println("cash will be collected at deliveryAddess: " + deliveryAddess);
        marksAsCompleted();

    }
    @Override
    public boolean validate(){
        return deliveryAddess !=null && !deliveryAddess.isEmpty();
    }
}

