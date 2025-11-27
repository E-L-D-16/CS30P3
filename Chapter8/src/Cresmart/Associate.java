package Cresmart;

public class Associate extends Employee
{
  private double hourlyPayrate;
  
  
  
  public Associate(String fn, String ln, double hrrate)

  {
   super(fn,ln);
   hourlyPayrate = hrrate;
    
  
  }	
      
  
     public double pay(double hours) 
    {
    	 
       double payEarned;
  
       
       if( hours > 40)
   {
	  payEarned = ((hourlyPayrate*40)
                  +(hourlyPayrate * 1.5) * (hours - 40));
	 
   }
   else
   {
	   payEarned = hours * hourlyPayrate;
	   
   }

       
       return payEarned;

}
  public String toString() 
  {
	  return(super.toString()+
			  ", Associate"
			  +"Pay rate: "
			  + hourlyPayrate);
	  
	  
  } 
	
}
