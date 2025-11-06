package Day3;

import java.util.*;

public class EvenCount {
	public static int countEvenNumbers(int[] arr) {
		int count = 0;
		
		for(int num : arr) {
			if(num%2==0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		for(int i=0;i<5;i++) {
			arr[i] = sc.nextInt();
		}
		
		int result = countEvenNumbers(arr);
		
		System.out.println(result);

	}

}
