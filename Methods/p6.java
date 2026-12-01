/*
Create a java Application where we have one class it contains a non-static method like m1 having parameters String and return nothing, a static method m2 having parameters having float and returns nothing both methods have to print value of parameter then invoke both the methods under main method.
*/

class Demo{
	void m1(String s){
	System.out.println(s);
	}
	static void m2(float f){
	  System.out.println(f);
        }
	
	public static void main(String args[]){
		Demo x = new Demo();
                x.m1("xyz");
                m2(12.5f);
}
}