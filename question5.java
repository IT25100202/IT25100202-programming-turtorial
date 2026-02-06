public class  question5{
	 public static void main(String[]args){
		 
    		 
        		 
		double first;
		double second; 
		 
		 
		first=square(add(multiply(3,4),multiply(5,7))); 
		 
		 System.out.println("answer for first one is"+" "+first);
		 
		 
		 second=add(square(add(4,7)),square(add(8,3)));		 
		 
		 System.out.print("the second number is"+" "+second);
		 
		 
		 
		 
		 
		 
	 }	 
	 	 
	 	 
	  public static double add(double x,double y){	 
		  double add=0;
		   return  add=x+y;
	  }
		 
	    public static double multiply(double x,double y){	  
		  double multiply=0;
		   return  multiply=x*y;
		 
		}
	  
	  
	     public static double square(double z){
	         double square=0;
	           return  square=z*z;
	  
	  
		 }
	  
	  
	 
}	 