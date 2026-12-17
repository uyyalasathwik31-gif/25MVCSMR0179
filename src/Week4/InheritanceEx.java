package Week4;

class sathwikDad{
    int height(){
        return 510;
    }
}
class sathwik extends sathwikDad{
    int height(){
        return 6;
    }
}
public class InheritanceEx {
    public static void main(String[] args) {
        sathwik obj = new sathwik();
        System.out.println(obj.height());
    }
}
/*
inheritance
acquiring properties & methods from 1 class to
another class
total 5
single
multilevel
hierarchial
java doesn't support multiple
 */