package dipuapplication.com;

public class dipu36 {
	void meth1() {
		System.out.println("implementing string handling");
		String s1="java";
		
		String s2=new String("java");
		
		char c[]= {'j','a','v','a'};
		String s3=new String(c);
		
		String s4=new String(c,1,2);
		
		System.out.println("s1 : "+s1);
		System.out.println("s2 : "+s2);
		System.out.println("s3 : "+s3);
		System.out.println("s4 : "+s4);
	}
	void meth2() {
		System.out.println("meth2() called");
		String s="java";
		System.out.println("before concatenation s : "+s);
		System.out.println(s.concat("is awesome"));
		System.out.println("after concatenation s : "+s);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dipu36 aobj=new dipu36();
		aobj.meth2();

	}

}
