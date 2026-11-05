


public class BankAccount {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	private final double DAILY_LIMIT;
	private double withdrawnToday;

	public BankAccount(String accountNumber, String accountHolder, double balance, double dAILY_LIMIT) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
		DAILY_LIMIT = dAILY_LIMIT;
		this.withdrawnToday = 0.0;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Successfully Deposited ");
		}
		else
		{
			System.err.println("Invalid deposit amount!");
		}
	}
	public void withdraw (double amount)
	{
		if (amount <= 0)
		{
			System.out.println("Amount must be positive!");
		}
		else if(amount > balance)
		{
			System.err.println("Declined: Insufficent account balance!");
		}
		else if((withdrawnToday + amount) > DAILY_LIMIT)
		{
			System.err.println("Declined: Exceeds daily ATM limit of Rs. " +DAILY_LIMIT);
		}
		else
		{
			balance = balance - amount;
			withdrawnToday = withdrawnToday + amount;
			System.out.println("Withdrawal successful : Rs. " +amount);
			System.out.println("Remaining balance: Rs. " +balance);
		}
	}
	public void displayAccountSummary()
	{	
		System.out.println("\n --- Account Summary --- ");
		System.out.println("Account Number : " +accountNumber);
		System.out.println("Account Holder Name : " +accountHolder);
		System.out.println("Current Balance : " +balance);
		System.out.println("Remaining Daily Limit : " +(DAILY_LIMIT - withdrawnToday));
	}
	

}
