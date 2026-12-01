class Demo {
	static int i = 1000;
	static float f = 12.5f;
	static long l;

	String s = "Xyz";
	double d;
	char ch;

	public static void main(String... v){
		System.out.println(i);
		System.out.println(Demo.f);
		System.out.println(l);

		Demo obj = new Demo();
	
		System.out.println(obj.s);
		System.out.println(obj.d);
		System.out.println(obj.ch);

		Demo obj1 = new Demo();
	}
	
	
}