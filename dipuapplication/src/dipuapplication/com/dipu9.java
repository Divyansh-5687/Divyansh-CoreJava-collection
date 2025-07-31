package dipuapplication.com;
import java.util.*;
public class dipu9 {
	public static void main(String[] args) {
		int i,num,count=0,a,b,c,sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("armstrong number between 1 to 1000");
		for(i=1;i<=1000;i++) {
			num=i;
			while(num>0) {
				b=num%10;
				sum=sum+(b*b*b);
				num=num/10;
			}		
				if(sum==i)
					System.out.println(i+" ");
				sum=0;
			
		}
	}
	
}
