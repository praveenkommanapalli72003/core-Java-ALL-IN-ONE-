/*
Create a java Application where we have one class it contains one non - static method like m1 and having parameter boolean which is going to return long this method has to display parameters values and return values invoke this method under main method.
*/


class Ego {
     long m1(boolean d) {
     System.out.println("Parameter value: " + d);

        return 12345678L;
    }

    public static void main(String args[]) {

        Ego e = new Ego();

        long x = e.m1(true);

        System.out.println("Return value: " + x);
    }
}
