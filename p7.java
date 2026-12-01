class Demo {
	static int i = 1000;
	static float f = 12.5f;
	static long l;
	static char v;

	String s1 = "Xyz";
	double s2;
	char s3;
	float s4 = 10.9f;
	

	public static void main(String[] args){
		
 	    	int i = 2000;
		float f = 13.50f;
		long l = 2345666;
		char v = 'A';

		System.out.println(i);
		System.out.println(f);
		System.out.println(l);
		System.out.println(v);

		System.out.println(Demo.i);
                System.out.println(Demo.f);
		System.out.println(Demo.l);
		System.out.println(Demo.v);

		Demo obj = new Demo();
	
		System.out.println(obj.s1);
		System.out.println(obj.s2);
		System.out.println(obj.s3);
		System.out.println(obj.s4);

	}
	
	
}