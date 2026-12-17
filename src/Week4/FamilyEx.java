package Week4;
class Grandmother{
    void chubby(){
        System.out.println("chubbiness");
    }
}
class Mother extends Grandmother{

}
class Rakesh extends Mother{

}
public class FamilyEx {
    public static void main(String[] args) { 
        Rakesh obj = new Rakesh();
        obj.chubby();
    }
}
