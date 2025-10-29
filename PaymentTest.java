import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {
        System.out.println("Payment deatils..............");
        System.out.println("*****************************");
        Payment cash =  new CashOnDelivery(5000,"LKR","1A,Hathnagoda,Muruthagahamula");
        Payment bank = new BankTransfer(10000,"LKR", "HNB", "123456789", "REF123");
        Payment credit = new  CreditCardPayment(7500, "LKR", "4111111111111111", "Gayantha Hathnagoda", "12/27", 50000);
        Payment debit =  new DebitCardPayment(3500, "LKR", "5111111111111111", "Gayantha Hathnagoda", "10/25", 10000);

        List<Payment> payments = new ArrayList<>();
        payments.add(cash);
        payments.add(bank);
        payments.add(credit);
        payments.add(debit);

        for(Payment pay : payments){
            pay.processPayment();
            pay.generateRecepit();
            System.out.println("----------------------");

        }


    }
}

