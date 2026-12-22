public class Manager extends Employee
{
	public Manager(String name, double baseSalary) {
		super(name, baseSalary);
	}
	@Override
	public double calculateBonus()
	{
		return baseSalary * 0.15;
	}
	@Override
	public double calculateBonus(double performanceRating, double festivalBonus)
	{
		return (baseSalary * 0.15 * performanceRating) + festivalBonus;
	}
	public void display()
	{
		System.out.println(name + " " + baseSalary);
	}

}
