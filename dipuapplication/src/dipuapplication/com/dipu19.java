package dipuapplication.com;

public class dipu19 {
	int meth1(int x,int y) {
		System.out.println("meth1() called");
		return x+y;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dipu19 aobj=new dipu19();
		System.out.println(aobj.meth1(99, 1)+1);

	}

}
