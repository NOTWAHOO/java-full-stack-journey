
public class Account {

}

class AccountDriver extends Account
{
	public static void main(String[] args) {
		System.out.println("AccountDriver.main()... START ");
		
		String name = args[0];
		int marks = Integer.parseInt(args [1]);
		System.out.println(name);
		System.out.println(marks);
		
		System.out.println("AccountDriver.main()... END ");
		
	}
	}