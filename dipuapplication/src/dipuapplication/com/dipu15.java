package dipuapplication.com;

public class dipu15 {
	void meth1(int a, int b)
	{
		System.out.println("meth1() called");
		System.out.println("a value :"+a);
		System.out.println("b value :"+b);
	}

	public static void main(String[] args) {
		System.out.println("start");
		dipu15 aobj=new dipu15();
		aobj.meth1(99,1);
		System.out.println("end");
		

	}

}
