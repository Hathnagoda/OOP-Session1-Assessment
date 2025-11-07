import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {
        System.out.println("=== Payment Details ===");
        System.out.println("*****************************");
        Payment cash =  new CashOnDelivery(5000,"LKR","1A,Hathnagoda,Muruthagahamula");
        Payment bank = new BankTransfer(10000,"LKR", "HNB", "123456789", "REF123");
        CreditCardPayment credit  = new  CreditCardPayment(7500, "LKR", "4111111111111111", "Gayantha Hathnagoda", "12/27", 50000);
        DebitCardPayment debit =  new DebitCardPayment(3500, "LKR", "5111111111111111", "Gayantha Hathnagoda", "10/25", 10000);

        List<Payment> payments = new ArrayList<>();
        payments.add(cash);
        payments.add(bank);
        payments.add(credit);
        payments.add(debit);

        for(Payment pay : payments){
            System.out.println("Reference ID: "  + pay.getReference());
            System.out.println("Valid:" +pay.validate());
            pay.processPayment();
            pay.generateRecepit();
            pay.marksAsCompleted();
            System.out.println("----------------------");

            System.out.println("\n=== Applying Discounts ===");

            Discount creditDiscount = credit;
            Discount debitDiscount = debit;

            System.out.println("Credit card original: " + credit.amount);
            System.out.println("Credit card after 10% discount: " + creditDiscount.applyDiscount(10));
            System.out.println("Final payable amount (credit): " + creditDiscount.finalAmount());

            System.out.println("Debit card original: " + debit.amount);
            System.out.println("Debit card after 5% discount: " + debitDiscount.applyDiscount(5));
            System.out.println("Final payable amount (debit): " + debitDiscount.finalAmount());

        }


    }
}

