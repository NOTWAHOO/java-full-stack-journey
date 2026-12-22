

public class AccountMgmt {
	void openAccount ( String name, String address)
	{
		System.out.println("AccountMgmt.openAccount()... START ");
		
		activateAccount("4545626");
		System.out.println("AccountMgmt.openAccount()... END ");
	}

	private void activateAccount(String accNo) {
		System.out.println("AccountMgmt.activateAccount()... START ");
		try {
			checkAccountStatus(null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("AccountMgmt.activateAccount()... END ");

	}
		private boolean checkAccountStatus ( String accNo) throws Exception
		{
			try 
			{
				accNo.startsWith("SBI");	// NPE --> Risky code
			}
			catch (NullPointerException e)
			{
				// throw --> create new exception object and throw it to the caller
				throw new Exception (" Accoutn number is not starting with SBI ");	// checked --> must be handled at the time of compilation
				
			}
			return false;
		}
}
