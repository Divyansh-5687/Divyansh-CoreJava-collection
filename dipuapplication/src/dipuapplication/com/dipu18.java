package dipuapplication.com;

public class dipu18 {
	int meth1() {
		System.out.println("hi");
		return 100;
	}

	public static void main(String[] args) {
		System.out.println("start");
		int x=10;
		System.out.println(x);
        
		dipu18 aobj=new dipu18();
		int s=aobj.meth1();
		System.out.println(s);
		
		System.out.println("end");
	}

}
