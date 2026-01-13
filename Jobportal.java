package Assignment120126;

import java.util.Scanner;

public class Jobportal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		try {
			if(age < 21 || age >35) {
				throw new InvalidAgeException("Invalid Age");
				
			}
			System.out.println("Ragistration Successful");
			
		}
		catch(InvalidAgeException ob)
		{
			ob.printStackTrace();
		}
		finally {
			System.out.println(" Age eligibility");
		}

	}

}
class InvalidAgeException extends RuntimeException{
	public InvalidAgeException(String msg) {
		super(msg);
	}
}