/*
Create a java Application where we have one class, it contains one non-static method like display, which is going to return nothing and does not have any formal parameters, this method has to print any user-friendly message on the console. Invoke this method under the main method.
*/

class DEO{
	void display(){
		int a = 10;
		int b = 20;
		int c = a+b;
		System.out.println("Hi I am Display Method");
		System.out.println(c);

		
	}
	public static void main(String args[]){
		DEO d = new DEO();
		d.display();
}
}