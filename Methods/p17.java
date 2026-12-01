/*
Create a java Application where we have one class It contains two non – static variables and with initialization of a value and one non – static method show method this method is going to display the values of non – static variables with three different Object.
*/

class Demo{
	int i=100;
	String x ="Abc";
	void show(){
		System.out.println(i);
		System.out.println(x);
}
public static void main(String args[]){
	Demo obj1 = new Demo();
	Demo obj2 = new Demo();
	Demo obj3 = new Demo();
	
	obj1.show();
	obj2.show();
	obj3.show();

	obj3.x="XZY";
	obj3.show();
}
}