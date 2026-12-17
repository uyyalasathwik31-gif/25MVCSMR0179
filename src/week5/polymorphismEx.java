package week5;
 class mat{
     int add(int a,int b){
     return a + b;
 }
     int add(int a,int b,int c){
         return a + b + c;
     }
 }

public class polymorphismEx {
    public static void main (String[]args){
        mat obj = new mat();
        int res1 = obj.add(10,20);
        int res2 = obj.add( 10,20,30);
        System.out.println("addition:"+res1);
        System.out.println("addition:"+res2);
    }
}
/*
polymorphism - 2 types

compiletime polymorphism(method overloading)
runtime polymorphism(method overrinding)

compiletime polymorphism (method overloading)
--------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
-----------------------------------------
runtime polymorphism (method overring)
------------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same
 */
