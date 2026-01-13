package Assignment120126;

import java.util.Scanner;

public class CalculateMarks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of subjects :");
		int n= sc.nextInt();
		
		int [] marks = new int[n];
		int total = 0;
		System.out.println("Enter marks");
		for(int i = 0; i < n; i++) {
			marks[i] = sc.nextInt();
			total +=marks[i];
		}
		
		System.out.println("total marks :"+ total);
	}

}
