class Main{
	static int i = 200;
	float f = 23.00f;
	
	public static void main(String[] args){
		String s = "Abc";
		System.out.println("local variable:"+s);
		System.out.println("static variable:"+Main.i);
		
		Main x = new Main();
		System.out.println("non-static variable/Instance:"+x.f);
}
}