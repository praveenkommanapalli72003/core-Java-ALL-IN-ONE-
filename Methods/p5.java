/*
Create a java Application where we have one class, it contains one static method like ab, it contains one parameter like String, which is going to print the value of the String parameter, this method is going to return nothing float, invoke this method under the main method and print return value.
*/

class Main{
	static float ab(String s){
		System.out.println(s);
		return 12.5f;
	}
	public static void main(String args[]){
		System.out.println(ab("xyz"));

		float f =ab("Abc");
		System.out.println(f);
}
}