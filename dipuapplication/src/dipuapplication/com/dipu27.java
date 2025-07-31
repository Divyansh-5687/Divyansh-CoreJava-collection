package dipuapplication.com;

public class dipu27 {
	void meth1()
	{
		System.out.println("meth1() called");
	}
	protected void finalize()
	{
		System.out.println("garbage has been collected");
	}
    public static void main(String[] args) {
		dipu27 aobj1 = new dipu27(); 
		dipu27 aobj2 = new dipu27(); 
		
		System.out.println("aobj1 getdipu27() : "+aobj1.getClass());
		System.out.println("aobj2 getdipu27() : "+aobj2.getClass());
		// getClass() : it is going to return the fully qualified class name
		System.out.println();
		
		System.out.println("aobj1 toString() : "+aobj1.toString());
		System.out.println("aobj2 toString() : "+aobj2.toString());
		// to String():it is going to convert an object into a string format
		System.out.println();
		
		aobj1.meth1();
		aobj1=null;
		System.gc();
	}

}
