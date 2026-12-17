package week2_programs;
class baby{
    String name;
    int age;
    public baby(String name){
        this.name = name;
    }
    void cry(){
        System.out.println("babyis crying for ps5");
    }
}

public class babyexample {
    public static void main(String[] args) {
        baby obj = new baby("chiku");
        System.out.println(obj.name);

    }
}
