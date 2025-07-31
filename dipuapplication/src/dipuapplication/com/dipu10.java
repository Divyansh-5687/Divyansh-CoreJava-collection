package dipuapplication.com;
import java.util.*;
public class dipu10 {
	public static void main(String[] args) {
		/*int n1,n2,lcm,gcd=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two positive number: ");
		n1=sc.nextInt();
		n2=sc.nextInt();
		//gcd=sc.nextInt();
		for (int i=1;i<=n1 && i<=n2;++i) {
			if (n1%i==0 && n2%i==0 ) {
				gcd=i;
				
			}
			
		}
		lcm=(n1*n2)/gcd;
		System.out.println("the lcm of two numbers:"+lcm);
		*/
		int a,b,i,hcf=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter two positive number: ");
		a=sc.nextInt();
		b=sc.nextInt();
		for (i=1;i<=a || i<=b;i++ ) {
			if (a%i==0 && b%i==0)
				hcf=i;
			
		}
		System.out.println("Hcf of two number: "+hcf);
	}

}
