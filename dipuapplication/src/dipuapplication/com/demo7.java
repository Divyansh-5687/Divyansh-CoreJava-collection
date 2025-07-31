package dipuapplication.com;
import java.util.*;
public class demo7 {
	public static void main(String[] args) {
		int n;
		int count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		n=sc.nextInt();
		while(n!=0) {
			n=n/10;
		    count++;
		}    
		System.out.println("the number of digits:"+count);
	
		
		
	}

}
