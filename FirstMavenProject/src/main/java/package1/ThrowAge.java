package package1;

import java.util.Scanner;

public class ThrowAge {
	
	public static void validate(int age) throws InvalidAgeException
	{
		if(age>18)
		{
			System.out.println("elligible to vote");
	}
	
	else
	{
		throw new InvalidAgeException("Not elligible to vote");
	}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s=new scanner(system.in);
		System.out.println("enter age");
		int age=s.nextInt();
		try {
			vote(age);
	} 
	catch (InvalidAgeException e)

		validate(15);
	}

}
