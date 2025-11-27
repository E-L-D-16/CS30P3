package Cresmart;

public abstract class Employee
{

	private String firstName, LastName;
	
	//Constructor method
	
	public Employee(String fn, String ln)
	{
		firstName = fn;
		LastName = ln;
		
	}
	
	
	public String toString()
	{
		return(firstName+ "   " +LastName);
	}
	
	 abstract double pay(double period);
	
	
	
}
