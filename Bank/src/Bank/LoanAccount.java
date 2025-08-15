package Bank;

public class LoanAccount extends BankAccount{
		private double monthlypayment;
		private double LoanAmt ;
		private double interestrate;
		private int LoanTerm;
		LoanAccount(String AccNumber ,String HolderName,double  LoanAmt , double interestrate, int LoanTerm){
		super(AccNumber,"Loan" ,HolderName , 0.0 );
		this.LoanAmt = LoanAmt;
		this. interestrate =  interestrate;
		this.LoanTerm= LoanTerm;
		calculatemonthpayment();
		}
	
private void calculatemonthpayment() {
	double monthlypayment = interestrate / 12;
	monthlypayment = (LoanAmt  + interestrate )/ (1 - Math.pow(1 + monthlypayment, -LoanTerm));
	
}

public void makePayment(double paymentAmount) {
	if (paymentAmount > monthlypayment) {
		System.out.println("Payment is higher than the mothly payment, adjusting loan balance");
	}
	LoanAmt -= paymentAmount;
	System.out.println("Payment made: $"  + paymentAmount);
	
	if (LoanAmt <= 0) {
		System.out.println("Loan is fully paid off.");
	}
	
}
public void displayLoan() {
	System.out.println("\n Loan Account Deatils");
	System.out.println("Account Number " + getAccNumber());
	System.out.println("Account Holder" + getHolderName());
	System.out.println("Loan Amt " + LoanAmt);
	System.out.println("Interest Rate :" + interestrate);
	System.out.println("Loan Term " + LoanTerm + "months");
	System.out.println("Make Payment : $" + monthlypayment);
	
}

}
