/*
Create a Java application where we have one class it containing one static variable and one non-static (instance) variable, a static method m1 with a parameter and no return value, a non-static method m2 with a parameter and a return type, a static method m3 without a parameter and with a return type, and a non-static method m4 without a parameter and with no return value. Invoke the m1 method inside the m2 method, the m2 method inside the m3 method, the m3 method inside the m4 method, and the m4 method inside the main method. 
     Condition: Create only one object throughout the class.
*/
class A
{
	static int i = 100;
	String s ="XYZ";
	
	static A obj = new A();
	static void m1(float f){
		System.out.println(f);
 }
long m2(Boolean b){
	System.out.println(b);
	m1(12.5f);
	return 123456782;
}
static double m3(){
	System.out.println("m3 method");
	System.out.println(obj.m2(false));
	return 1250.00;
}
void m4(){
	System.out.println("m4 method");
	System.out.println(m3());
}
public static void main(String args[]){
	obj.m4();
	
}
}
















	
