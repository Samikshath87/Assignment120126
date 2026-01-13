package Assignment120126;

import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your marks");
		double marks = sc.nextDouble();
		
		try {
			if(marks<0 || marks>100) {
				
				throw new InvalidmarksException("Invalid Marks");
			}
			
			System.out.println(" Marks saved successfully");
		}
		catch(InvalidmarksException ob) {
			ob.printStackTrace();
		}

	}

}
 class InvalidmarksException extends RuntimeException{
	 public InvalidmarksException(String msg) {
		 super(msg);
	 }
 }