package Bank;

public class SavingAccount extends BankAccount {
private double interestrate;

public SavingAccount(String accNumber, String holderName, double balance, double interestrate) {
	super(accNumber, "Saving", holderName, balance);
	this.interestrate = interestrate;
}

public void applyInterest(int months) {
	double monthlyinterestrate = interestrate / 12;
	double interest = getBalance()*monthlyinterestrate * months;
	setBalance(getBalance() + interest); 
	
	System.out.println("Interest Applied for " + months + "months : ");
	System.out.println("Initial Balance : $" + (getBalance()- interest));
	System.out.println("Interet Rate" + (interestrate / 100) + "%");
	System.out.println("Monthly Interrest Rate" + (monthlyinterestrate * 100) +"%");
	System.out.println("Interest applied :" +interest );
	System.out.println("New balnace after applying interest : $" + getBalance());
	
}
}
