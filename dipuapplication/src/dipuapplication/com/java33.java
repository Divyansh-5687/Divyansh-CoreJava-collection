package dipuapplication.com;

import java.util.Arrays;

public class java33 {
	String [] meth1(int x, int arr[])
	{
		System.out.println("meth1() called");
		System.out.println("x : "+x);
		System.out.println("arr : "+Arrays.toString(arr));
		
		String msg[]= {"hhi, hello"};
		return msg;
	}

	public static void main(String[] args) {
		java33 aobj=new java33();
		System.out.println("meth1 is returning : "+Arrays.toString(aobj.meth1(50, new int[] {11,22,33})));

	}

}
