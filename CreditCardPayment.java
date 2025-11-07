public class CreditCardPayment extends CardPayment implements Discount{
    public double creditLimit;
    public double discountedAmount;

    public CreditCardPayment(double amount, String currency,String cardNumber, String cardholderName, String expiryDate, double creditLimit) {
        super(amount, currency,cardNumber,cardholderName,expiryDate);
        this.creditLimit = creditLimit;
    }
    @Override
    public void processPayment() {
        System.out.println("Charging credit card with limit "+creditLimit +" for amount " + amount);

    }
    public void applyInterest() {
        System.out.println("Applying interest if payment is not settled by due date");

    }
    @Override
    public double applyDiscount(double percent){
        discountedAmount = amount * (1 - percent/100);
        return discountedAmount;

    }
    @Override
    public double finalAmount() {
        return discountedAmount;
    }


}


