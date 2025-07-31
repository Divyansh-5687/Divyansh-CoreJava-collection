package dipuapplication.com;

public class dipu22 {
	int meth1()
	{
		System.out.println("hi");
		return 99;
	}
	int meth2()
	{
		System.out.println("hello");
		return 1;
	}
	void meth3(int x, int y)
	{
		System.out.println("==>"+(x+y));
		System.out.println("java is awesome");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dipu22 aobj = new dipu22();
		aobj.meth3(aobj.meth1(),aobj.meth2());
		

	}

}
