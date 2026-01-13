package Assignment120126;

import java.util.Scanner;

public class EvenNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int even_count = 0;
System.out.println("enter number");
int num = sc.nextInt();

System.out.println("enter any number");
int[] number = new int[num];

for(int i=0;i<num;i++){
	number[i]=sc.nextInt();
}
for(int i=0;i<num;i++) {
	if(number[i]%2==0) {
		even_count ++;
	}	
}
System.out.println("Total even no :" + even_count);

}
}

