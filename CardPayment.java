public class CardPayment extends Payment{
    public String cardNumber;
    public String cardholderName;
    public String expiryDate;

    public CardPayment(double amount, String currency,String cardNumber, String cardholderName, String expiryDate){
        super(amount,currency);
        this.cardNumber = cardNumber;
        this.cardholderName = cardholderName;
        this.expiryDate = expiryDate;
    }
    @Override
    public void processPayment() {
        System.out.println("Authorizing card payment for "+cardholderName+"...");

    }
    @Override
    public boolean validate() {
        return cardNumber != null && !cardNumber.isEmpty() && expiryDate != null && !expiryDate.isEmpty();
    }
}
