/*
Create a java application where we have one class it contains non-static method like m1 having parameter which is going to return nothing, static method m2 having parameter and return type and non – static method like m3 with parameter and return type then invoke non – static methods under static method then static method under main method.
*/

class Main {

    // Non-static method m1
    // Parameter: int a
    // Return type: void
    void m1(int a) {
        System.out.println("M1 method: " + a);
    }

    // Static method m2
    // Parameter: int b
    // Return type: int
    static int m2(int b) {
        System.out.println("M2 method: " + b);
        return b * 2;
    }

    // Non-static method m3
    // Parameter: int c
    // Return type: int
    int m3(int c) {
        System.out.println("M3 method: " + c);
        return c + 10;
    }

    // Static method to invoke non-static methods
    static void display() {

        Main obj = new Main();

        obj.m1(10);

        int result = m2(20);
        System.out.println("M2 Return: " + result);

        int result2 = obj.m3(30);
        System.out.println("M3 Return: " + result2);
    }

    public static void main(String[] args) {

        display();

    }
}