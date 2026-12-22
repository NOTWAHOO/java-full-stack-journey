class Employee {
	
	String name;
	double baseSalary;
	
	public Employee(String name, double baseSalary) {
		super();
		this.name = name;
		this.baseSalary = baseSalary;
	}

	public double calculateBonus()
	{
		return baseSalary * 0.05;
	}
	
	public double calculateBonus(double performanceRating)
	{
		return baseSalary * 0.05 * performanceRating;
	}
	public double calculateBonus(double performanceRating, double festivalBonus)
	{
		return (baseSalary * 0.05 * performanceRating) + festivalBonus;
	}
	public void display()
	{
		System.out.println(name + " "+ baseSalary);
	}
	
}
