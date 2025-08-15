package Bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankAccount{
	List<BankAccount>accounts=new ArrayList<>();
	private String AccNumber;
	private String Type;
	private String HolderName;
	private double Balance;
	public String getAccNumber() {
		return AccNumber;
	}
	public BankAccount(String accNumber, String type, String holderName, double balance) {
		super();
		AccNumber = accNumber;
		Type = type;
		HolderName = holderName;
		Balance = balance;
	}
	public void setAccNumber(String accNumber) {
		AccNumber = accNumber;
	}
	public String getType() {
		return Type;
	}
	public void setType(String type) {
		Type = type;
	}
	public String getHolderName() {
		return HolderName;
	}
	public void setHolderName(String holderName) {
		HolderName = holderName;
	}
	public double getBalance() {
		return Balance;
	}
	public void setBalance(double balance) {
		Balance = balance;
	}
	
	public void CreateAccount() {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter Account Number ");
	 String AccNumber =  sc.next();
	 System.out.println("Enter Type (Saving/Current/Loan): ");
	 String Type = sc.next();
	 System.out.println("Enter Bank Holder Name ");
	 String HolderName = sc.next();
	 System.out.println("Balance ");
	 double balance = sc.nextDouble();
	 BankAccount newAccount;
	 if(Type.equalsIgnoreCase("Saving"))
	 {
		System.out.println("Enter Interest rate in percentage");	
		double InterestRate = sc.nextDouble()/100;
		newAccount = new SavingAccount(AccNumber , HolderName , balance,InterestRate);
		
	 } else if(Type.equalsIgnoreCase("Current"))
	 {		 newAccount= new Current(AccNumber , HolderName , balance);
	 }
	 else if(Type.equalsIgnoreCase("Loan")) {
		 System.out.println("Enter Loan Amount $" );
		 double LoanAmt = sc.nextDouble();
		 System.out
		 .println("Enter Interest Rate ");
		 double interestrate = sc.nextDouble()/100;
		 System.out.println("Enter Loan Term (in months)");
		 int LoanTerm = sc.nextInt();
		 newAccount= new LoanAccount(AccNumber ,HolderName, LoanAmt , interestrate, LoanTerm);
	 } else {
		 System.out.println("Invalid Account Type Please Enter either 'Saving','Current','Loan'");
		 return;
	 }
	 accounts.add(newAccount);
	 System.out.println("Account Created Successfully");
	}
		class Current extends BankAccount{
		Current(String AccNumber , String HolderName , double Balance){
		super(AccNumber , "Current" , HolderName , Balance);
		}
	}
		private BankAccount findAccount(String AccNumber) {
			for (BankAccount account : accounts) {
				if(account.getAccNumber().equals(AccNumber) ) {
					return account;
					
				}
			}
			return null;
			
		}
		public void displayAccount() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Display Account Deatils");
		System.out.println("Enter Account Number");
		String AccNumber = sc.next();
		BankAccount account = findAccount(AccNumber);
		if(account != null)
		{
	
			account.displayAccountDeatils();
		}
		else {
			System.out.println("Account Not Found");
			
		}
		}
		public void displayAccountDeatils() {
			System.out.println("\n Account Deatils");
			System.out.println("Account Number " + AccNumber);
			System.out.println("Account Holder" + HolderName);
			System.out.println("Account Type " + Type);
			System.out.println("Balance $" + Balance);
			
		}
		public void deposit() {
			Scanner sc = new Scanner(System.in);
			System.out.println("\n Deposit Amount");
			System.out.println("Enter Account Number");
			String AccNumber = sc.next();
			System.out.println("Enter Deposit Amount");
			double amount = sc.nextDouble();
			BankAccount account = findAccount(AccNumber);
			if(account != null) {
				account.deposit(amount);
			} else {
				System.out.println("Account Not Found");
			}
			
		}
		public void deposit(double amount) {
			Balance += amount;
			System.out.println("Amount Deposit : $ " + amount);
		}
		public void withdraw() {
			Scanner sc = new Scanner(System.in);
			System.out.println("\n Withdraw Amount");
			System.out.println("Enter Account Number");
			String AccNumber = sc.next();
			System.out.println("Enter Withdraw Amount");
			double amount = sc.nextDouble();
			BankAccount account = findAccount(AccNumber);
			if(account != null) {
				account.withdraw(amount);
			} else {
				System.out.println("Account Not Found");
			}
			
		}
		public boolean withdraw(double amount) {
			if(Balance >= amount) {
				Balance -= amount;
				System.out.println("Amount Withdraw: $" +amount);
				return true;
			
			}
			else {
				System.out.println("Insufficient Fund and Overdraft Limit exceeded");
				return false;
			}
		}
		public void applyInterest() {
			Scanner sc = new Scanner(System.in);
			System.out.println("\n  Apply Interrest");
			System.out.println("Enter Account Number");
			String AccNumber = sc.next();
			System.out.println("Enter the number of months to apply interest fund");
			int months = sc.nextInt();
			BankAccount account = findAccount(AccNumber);
			if(account instanceof SavingAccount) {
				((SavingAccount) account).applyInterest(months);
			} else {
				System.out.println("Account Not Found");
			}
			
		}
		public void displayLoanDetails() {
			Scanner sc = new Scanner(System.in);
			System.out.println("\n  Display Loan Account Details");
			System.out.println("Enter Account Number");
			String AccNumber = sc.next();
			
			BankAccount account = findAccount(AccNumber);
			if(account instanceof LoanAccount) {
				((LoanAccount) account).displayLoan();
			} else {
				System.out.println("Account Not Found");
			}
			
		}
		
		public void makeLoanPayment() {
			Scanner sc = new Scanner(System.in);
			System.out.println("\n  Make Loan Payment ***");
			System.out.println("Enter Account Number");
			String AccNumber = sc.next();
			
			BankAccount account = findAccount(AccNumber);
			if(account instanceof LoanAccount) {
				System.out.println("Enter Payment Amount: $");
				double paymentAmount = sc.nextDouble();
				((LoanAccount) account).makePayment(paymentAmount);
			} else {
				System.out.println("Account Not Found or not a loan account");
			}
			
		}	
		}