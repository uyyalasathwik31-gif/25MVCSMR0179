package week2_programs;
class vishwa{
    vishwa(){
        System.out.println("constructor is called");
    }
    int students;
    int teachers;
    void teaching(){
        System.out.println(teachers);
    }
}

public class mallareddyexample {
    public static void main(String[] args) {
        vishwa obj = new vishwa();
        obj.teachers=55;
        obj.teaching();

    }

}