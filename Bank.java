package Assignment120126;

import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		//user input
	 Scanner sc = new Scanner(System.in);	
	
	 System.out.println("Enter Withdraw Amount");
	 int amount = sc.nextInt();
	  int balance = 5000;
	  int minbalance = 1000;
	 
		 try {
			 if(amount>(balance-minbalance)) {
				 throw new MinimunBalanceException("withdraw not successful");
			 }
			 System.out.println("withdraw successfull");
			 balance -= amount;
			 System.out.println(" Update balance :" + balance);
		 }
		 catch(MinimunBalanceException ob) {
			 ob.printStackTrace();
			 
		 }
		 finally {
			 System.out.println("State bank of india");
		 }

	}

}

//my exception
class MinimunBalanceException extends RuntimeException{
	public MinimunBalanceException(String msg) {
		super(msg);
	}
}