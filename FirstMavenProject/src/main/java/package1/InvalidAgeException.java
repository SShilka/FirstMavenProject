package package1;

public class InvalidAgeException extends Exception{
	
String message;
		
public InvalidAgeException(String message) {
	
	super(message);
	System.out.println(message);
}
}
