

public class DriverBankAccount {

	public static void main(String[] args) {
		BankAccount account = new BankAccount("SBI-879545", "Stephen Sabar", 50000.0, 20000.0);
		System.out.println("--- Transaction 1 : Withdraw 15000 ---");
		account.withdraw(15000.0);
		System.out.println("--- Transaction 2 : Withdraw 10000 ---");
		account.withdraw(10000.0);
		System.out.println("--- Transaction 3 : Deposit 5000 ---");
		account.deposit(5000.0);
		
		account.displayAccountSummary();

	}

}
