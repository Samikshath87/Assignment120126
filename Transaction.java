package Assignment120126;

import java.util.Scanner;

public class Transaction {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
System.out.println("Enter your amount");
 float amount = sc.nextFloat();
 
 try {
	 if(amount>50000)
	 {
		 throw new TransactionLimitExceededException("transaction failed");
	 }
	 System.out.println("Transaction Successfull");
 }
 catch( TransactionLimitExceededException ob) {
	 ob.printStackTrace();
 }
	}

}
 class TransactionLimitExceededException extends RuntimeException{
	 public  TransactionLimitExceededException(String msg) {
		 super(msg);
	 }
	 
 }