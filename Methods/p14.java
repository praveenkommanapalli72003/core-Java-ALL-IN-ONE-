/*
Create a Java application where we have one class containing one non-static variable, a non-static method x1 with a parameter and a return type, a static method x2 without a parameter but with a return type, and another non-static method x3 with a parameter and a return type. The return value of x1 must be passed to x2, and the return value of x2 must be passed to x3. Finally, invoke x3 inside the main method and print the result.

*/

class Ben{
	int i = 100;
	static Ben obj = new Ben();
	float x1(String s){
		System.out.println(s);
	return 12.0f;
}
static float x2(){
	System.out.println("x2 method");
	float f = obj.x1("Abc");
	return f;
}
float x3(double d){
	System.out.println(d);
	return x2();
}
public static void main(String args[]){
	System.out.println(obj.x3(1800.00));
}
}+