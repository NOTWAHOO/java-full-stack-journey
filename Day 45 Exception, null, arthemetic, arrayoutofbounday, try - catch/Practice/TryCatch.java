
public class TryCatch {
	public static void main(String[] args) {
		System.out.println("TryCatch.doSomething()... START");
		TryCatch catch1 = new TryCatch();
		catch1.doSomething();
		System.out.println("TryCatch.doSomething()... END");
		
	}
	public void doSomething()
	{
		System.out.println("TryCatch.doSomething()... START");
		String name = null;
		
		try {
		//Risky code --> code which may throw an exception.
		System.out.println(name.length());	//NPE -> not handled
		}
		catch (Exception e) // This can catch Exception's object and its child objects
		{
			System.out.println("Name is null.... ");
			e.printStackTrace();
		}
		System.out.println("TryCatch.doSomething()... END");
		
	}

}
