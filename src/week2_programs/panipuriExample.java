package week2_programs;
class Chatbandhar{
    Chatbandhar(){
        System.out.println("constructor is called");
    }
    int puri;
    int katlet;
    void katletMaking(){
        System.out.println(puri);
    }
    void puriMaking(){
        System.out.println(katlet);
    }
}

public class panipuriExample {
    public static void main(String[] args) {
        Chatbandhar obj = new Chatbandhar();
        obj.puri = 10;
        obj.katlet = 20;
        obj.puriMaking();
        obj.katletMaking();

    }
}