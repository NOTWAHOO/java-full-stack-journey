

public class Employee implements Cloneable {
	String name;
	String empcode;
	Address address;
	
	public Employee(String name, String empcode, Address address) {
		super();
		this.name = name;
		this.empcode = empcode;
		this.address = address;
	}
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
	

}
