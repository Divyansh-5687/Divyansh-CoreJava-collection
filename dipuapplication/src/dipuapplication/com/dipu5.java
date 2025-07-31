package dipuapplication.com;
import java.util.Scanner;
public class dipu5 {
	public static void main(String[] args) {
		int a,b,c,largest,temp;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first number:");
		a=sc.nextInt();
		System.out.println("enter the second number:");
		b=sc.nextInt();
		System.out.println("enter the third number:");
		c=sc.nextInt();
		//temp=a>b?a:b;
		//largest=c>temp?c:temp;
		//largest=c>(a>b?a:b)?c:((a>b)?a:b);
		if(a>=b && a>=c)
		//System.out.println("the largest number is:"+largest);
			System.out.println(a+"is the largest number");
		else if (b>=a && b>=c)
			System.out.println(b+"is the largest number");
		else
			System.out.println(c+"is the largest number");
		
	}

}
