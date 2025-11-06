package Day3;

import java.util.*;

public class MultipleCheck {
	
	public static int isExactMultiple(int N,int M) {
		if(N==0 || M==0) {
			return 3;
		}
		else if(N%M==0) {
			return 2;
		}
		else {
			return 1;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int M = sc.nextInt();
		
		int result = isExactMultiple(N,M);
		
		System.out.println(result);

	}

}
