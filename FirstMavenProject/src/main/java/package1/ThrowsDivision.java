package package1;

public class ThrowsDivision {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ThrowsDivision d1=new ThrowsDivision();
		
		try {
		System.out.println("Answer is:" +d1.division (10,0));
	} 
	catch (ArithmeticException e) 
		{
		System.out.println("Division by zero is not possible");
		}
	}
	public int division(int a, int b) throws ArithmeticException
	{
		return a/b;
	}
}
	
