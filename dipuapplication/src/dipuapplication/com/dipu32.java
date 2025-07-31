package dipuapplication.com;

import java.util.Arrays;
import java.util.Scanner;
public class dipu32 {
	Scanner sc=new Scanner(System.in);
    void meth1()
    {
    	System.out.println("please enter the length of the array");
    	int arr[]=new int[sc.nextInt()];
    	System.out.println("Length:"+arr.length);
    	System.out.println("please enter "+arr.length+" int eelements");
    	for(int i=0;i<arr.length-1;i++)
    	{
    		arr[i]=sc.nextInt();
    	}
    	System.out.println("data entered");
    	System.out.println(Arrays.toString(arr)+"\n");
    	
    	System.out.println("retriving the data in a forward direction");
    	for(int i=0;i<arr.length;i++)
    	{
    		System.out.println(arr[i]+" ");
    	}
    	System.out.println();
    	for(int i=arr.length-1;i>=0;i--)
    	{
    		System.out.println(arr[i]+" ");
    	}
    	System.out.println();
    	System.out.println("Retriving the data using for each");
    	for(int x:arr)
    	{
    		System.out.println(x+" ");
    	}
    	System.out.println();
    	System.out.println("****************************");
    	
    	int arr2[]=new int[arr.length];
    	for(int i=0,j=arr.length-1;j>=0;j--,i++)
    	{
    		arr2[i]=arr[j];
    	}
    	System.out.println("new array ==> "+Arrays.toString(arr2));
    	
    }
	public static void main(String[] args) {
		dipu32 aobj=new dipu32();
		aobj.meth1();

	}

}
