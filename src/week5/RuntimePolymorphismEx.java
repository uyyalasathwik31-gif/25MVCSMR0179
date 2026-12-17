package week5;
class sathwikdad{
    void laddu(){
        System.out.println("sathwikdad won");
    }
}
class sathwik extends sathwikdad{
    void laddu() {
        System.out.println("sathwik won");

    }
    void jumka(){
        System.out.println( "jumka");
        }
    }

public class RuntimePolymorphismEx {
    static void main() {
//        sathwikdad obj1 = new sathwikdad();
//        sathwik obj2 = new sathwik();
        sathwikdad obj = new sathwik();
        obj.laddu();
        sathwik obj3 = new sathwik();
        obj3.laddu();
        obj3.jumka();


    }
}
