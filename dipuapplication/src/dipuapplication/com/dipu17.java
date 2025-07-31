package dipuapplication.com;

public class dipu17 {
	void meth1()
	{
		System.out.println("meth1() called");
		new dipu17().meth2();
	}
	void meth2()
	{
		System.out.println("meth2() called");
	}

	public static void main(String[] args) {
		System.out.println("start");
		new dipu17().meth1();
		System.out.println("end");

	}

}
