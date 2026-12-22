

public class PaymentMgmt {
	public void doPayment(String account, int amount)
	{
		//check the balance
		try {
		checkBalance(account, amount);
		}
		catch (InsufficientBalanceException e) {
			throw new FundTransferException(" You do not have enough balance OR " 
											+" in case you have opened the account recently, " 
											+ " please wait for 24hrs before doing find transfer ");
			
		}
	}

	private boolean checkBalance(String account, int amount) {
		boolean checkBalanceStatus = false;
		int balance = 1000;
		if (amount > balance) {
			// balance is not enough
			throw new InsufficientBalanceException(
					account + "does not have enough balance and current balance is " + balance);
		} else {
			// allow to transfer fund
			checkBalanceStatus = true;

		}
		return checkBalanceStatus;
	}

}
