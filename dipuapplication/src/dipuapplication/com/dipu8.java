package dipuapplication.com;

import java.util.Scanner;

public class dipu8 {
	public static void main(String[] args) {
		int n,m;
		int count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		n=sc.nextInt();
		while(n>0) {
			m=n%10;
			
		    count=count+m;
		    n=n/10;
		}    
        System.out.println("sum of digits"+count);
	}

}
