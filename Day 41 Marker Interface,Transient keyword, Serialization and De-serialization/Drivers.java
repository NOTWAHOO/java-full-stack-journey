




public class Drivers {
	public static void main(String[] args) throws CloneNotSupportedException {
		Addresse addresse = new Addresse("16th Main", "27th Cross", "Bangalore");
		Employees emp1 = new Employees("Kodewala", "k213w", addresse);
		Employees clonedEmp = (Employees) emp1.clone();
		emp1.addresse.city = "Hyderbad";
		System.out.println(emp1.addresse.city);
		System.out.println(clonedEmp.addresse.city);
	}

}
