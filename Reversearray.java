package Assignment120126;

import java.util.Arrays;

public class Reversearray {

	public static void main(String[] args) {
		int [] arr = {101,102,103,104,105};
		for(int i = 0 ; i<arr.length/2 ; i++) {
			int temp = arr[i];
			arr[i] = arr[arr.length-1-i];
			arr[arr.length-1-i]= temp;
		}
System.out.println(Arrays.toString(arr));
		
	
		
	}

}
