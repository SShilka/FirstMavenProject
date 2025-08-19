package package1;

public class Haiclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
try 
{	
	int a[]= {1,2,3};
	System.out.println(a[4]);	
	
	int num=50/0;
	System.out.println(num);
}

catch(ArithmeticException e)
{
	System.out.println("Dicision by zero is not possible");
}

/*catch(ArrayIndexOutOfBoundsException e)
{
	System.out.println("Array Index out of bound");
}*/

catch(Exception e)
{
	System.out.println("Exception"+e);
}

finally {
System.out.println("Inside finally block");
}

System.out.println("hello");
	}

}
