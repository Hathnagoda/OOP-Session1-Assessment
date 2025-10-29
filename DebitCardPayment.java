public class DebitCardPayment extends CardPayment {
    double availableBalance;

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
}
