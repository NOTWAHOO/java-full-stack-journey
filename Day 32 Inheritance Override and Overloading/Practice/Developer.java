class Developer extends Employee
{
	public Developer(String name, double baseSalary) {
		super(name, baseSalary);
	}
	@Override
	public double calculateBonus()
	{
		return baseSalary * 0.10;
	}
	@Override
	public double calculateBonus(double performanceRating)
	{
		return baseSalary * 0.10;
	}
	public void display()
	{
		System.out.println(name + " "+ baseSalary);
	}
}
	
