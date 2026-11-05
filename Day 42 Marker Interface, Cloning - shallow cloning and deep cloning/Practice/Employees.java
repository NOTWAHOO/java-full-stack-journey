



public class Employees implements Cloneable{
	String name;
	String empcode;
	Addresse addresse;
	
	public Employees(String name, String empcode, Addresse addresse) {
		super();
		this.name = name;
		this.empcode = empcode;
		this.addresse = addresse;
	}
	@Override
	public Object clone() throws CloneNotSupportedException
	{
		Employees e = (Employees) super.clone();
		e.addresse = (Addresse)addresse.clone();
		return e;
	}

}
