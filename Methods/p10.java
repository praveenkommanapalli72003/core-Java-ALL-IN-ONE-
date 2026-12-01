/*
Create a Java application where we have one class containing an instance method add with two parameters and a return type, another instance method sub with two parameters and a return type, and a static method mul without parameters but with a return type. The mul method must multiply the return values of the add and sub methods and return the result
*/
class opera1{
	int add(int a, int b){
		int c = a+b;
		return c;
	}
     	int sub(int a, int b){
		int d = a-b;
		return d;
	}
        static int mul(){
		opera1 o = new opera1();
		int v=o.add(10,20);
		int x=o.sub(20,10);
		return v*x;
}
public static void main(String args[]){
	opera1 o = new opera1();
	System.out.println(o.add(10,20));
	System.out.println(o.sub(20,10));

	System.out.println(o.mul());

}
}


	