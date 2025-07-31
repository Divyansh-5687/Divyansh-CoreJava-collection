package dipuapplication.com;

public class dipu20 {
	int meth1()
	{
		System.out.println("hi");
		return 99;
	}
	int meth2()
	{
		System.out.println("hello");
		return new dipu20().meth1()+1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(new dipu20().meth2()/2);

	}

}
