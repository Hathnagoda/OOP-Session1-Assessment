public class DebitCardPayment extends CardPayment implements Discount {
    double availableBalance;
    double discountedAmount;

    public DebitCardPayment(double amount, String currency,String cardNumber, String cardholderName, String expiryDate,double availableBalance) {
        super(amount, currency,cardNumber,cardholderName,expiryDate);
        this.availableBalance = availableBalance;
    }
    @Override
    public void processPayment() {
        System.out.println("Debiting from account balance "+ availableBalance+" for amount "+ amount);
    }
    public void checkSufficientBalance() {
        System.out.println("checking if balance covers amount");
    }
    @Override
    public double applyDiscount(double percent){
        discountedAmount= amount * (1 - percent / 100);
        return discountedAmount;
    }
    @Override
    public double finalAmount() {
        return discountedAmount;
    }
}
