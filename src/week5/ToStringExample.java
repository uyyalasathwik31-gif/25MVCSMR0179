package week5;

class worker{
    int id;
    String name;

    public worker(int id,String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }
}
public class ToStringExample {
    static void main() {

        worker obj = new worker(101,"sai");
        System.out.println(obj);
    }
}
