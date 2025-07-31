package dipuapplication.com;

import java.util.Arrays;
public class dipu35 {
	int[] meth1()
	{
		int arr[]= {2,6,2};
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]==2 && arr[i+1]==3)
				arr[i+1]=0;
		}
		return arr;
	}

	public static void main(String[] args) {
		dipu35 aobj=new dipu35();
		int result[]=aobj.meth1();
		System.out.println(Arrays.toString(result));

	}

}
