package dipuapplication.com;

import java.util.Scanner;

public class dipu3 {
	public static void main(String[] args) {
		int r;
		double pi = 3.14,area;
		Scanner s = new Scanner(System.in);
		System.out.println("radius:");
		r=s.nextInt();
		area=pi*r*r;
		System.out.println("area of circle="+area);
		
	}

}
