/*
Create a Java application where we have one class containing three instance methods like add, sub, and mul, each having two parameters and a return type. The add method must return the addition of two parameters, the sub method must return the subtraction of two parameters, and the mul method must return the multiplication of two parameters. Invoke all three methods inside the main method and print their return values.
*/

class opera{
	int add(int a, int b){
		return a+b;
	}
	int sub(int a, int b){
		return a-b;
	}
	int mul(int a, int b){
		return a*b;
}
public static void main(String args[]){
	opera x = new opera();
	System.out.println(x.add(10,20));
	System.out.println(x.sub(10,20));
	System.out.println(x.mul(5,5));
}
}