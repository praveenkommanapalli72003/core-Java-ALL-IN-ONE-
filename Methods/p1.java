/*
1.Create a java application where we have one class it contains one static method like display which is going to return nothing and doesn't have any formal parameters. this method has to print any user message on the console. Invoke this method under main method.
*/
class DEO{
	static void display(){
		System.out.println("Hi I am Display Method");
		int a = 10;
		int b = 20;
		System.out.println(a+b);
		System.out.println("End the program");
		//logic
	}
	public static void main(String args[]){
		DEO.display();
}
}