package dipuapplication.com;

public class dipu26 {
	public String meth1()
	{
		System.out.println(35);
		return new dipu26().meth3(new dipu26().meth2())+new dipu26().meth4("here");
	}
	public int meth2()
	{
		System.out.println(25);
		return 25+5;
	}
	public String meth3(int a)
	{
		System.out.println(15);
		return "is";
	}
	public String meth4(String s)
	{
		System.out.println(45);
		return "awesome";
	}

	public static void main(String[] args) {
		dipu26 t = new dipu26();
		System.out.println("java "+t.meth1());                                 

	}

}
