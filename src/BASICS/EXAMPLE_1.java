package BASICS;

public class EXAMPLE_1 {
    public static void main (String[] args) {

        Mathh obj = new Mathh();
        int result = obj.add( 10, 20);

        System.out.println(result);



    }
}

class Mathh{

    int add(int a, int b) {
        return a + b;
    }
}
