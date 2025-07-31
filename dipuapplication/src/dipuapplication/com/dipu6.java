package dipuapplication.com;

import java.util.Scanner;

public class dipu6 {
	public static void main(String[] args) {
		int n;
		int fact=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("the first n natural number");
		n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			fact=fact*i;
			System.out.println(fact);
		}
	}

}
