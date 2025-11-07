public class BankTransfer extends Payment{
    public String bankName;
    public String accountnumber;
    public String referanceCode;

    public BankTransfer(double amount, String currency,String bankName, String accountnumber, String referanceCode){
        super(amount,currency);
        this.bankName=bankName;
        this.accountnumber=accountnumber;
        this.referanceCode=referanceCode;


    }

    @Override
    public void processPayment() {
        System.out.println("Initiating bank transfer to "+bankName+ " using account "+accountnumber+ " with reference "+referanceCode);
        marksAsCompleted();
    }
    @Override
    public boolean validate() {
        return bankName !=null && !bankName.isEmpty() && accountnumber != null && !accountnumber.isEmpty();
    }
}
