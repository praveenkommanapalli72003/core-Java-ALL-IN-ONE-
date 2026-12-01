/*
Create java application where we have one class its static variable and non – static variable and non - static method like m1 having parameters long, double then print the value of parameters and which is going to returns nothing and static method like m2 having a parameter char, boolean and return int value invoke all methods method under main method.
*/

class x{
	static int i = 100;
	double d = 1250.0;
	void m1(long l, double d){
		System.out.println(l);
		System.out.println(d);
        }
        static int m2(char h, Boolean b){
		System.out.println(h);
		System.out.println(b);
		return 0;
        }
        public static void main(String args[]){
		System.out.println(x.i);
		
	        x obj= new x();
		System.out.println(obj.d);

		obj.m1(12334555L,157585.90);
		System.out.println(m2('A',false));
}
}
