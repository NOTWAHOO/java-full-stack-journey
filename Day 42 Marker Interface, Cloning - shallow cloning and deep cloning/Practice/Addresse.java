

public class Addresse implements Cloneable{
	String line1;
	String line2;
	String city;
	
	public Addresse(String line1, String line2, String city) {
		super();
		this.line1 = line1;
		this.line2 = line2;
		this.city = city;
	}
	@Override
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
		
	}

}
