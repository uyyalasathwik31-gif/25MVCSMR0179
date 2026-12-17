package week5;
class ammama{

}
class amma extends ammama{

}
class son extends amma{

}
public class InstanceOfExample {
    static void main() {
        son obj = new son();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammama);
        System.out.println(obj instanceof amma);
        ammama obj1 = new amma();
        System.out.println(obj1 instanceof son);
        System.out.println(obj1 instanceof ammama);
        System.out.println(obj1 instanceof amma);
    }
}
/*
instance is an operator the check whether an object belongs to a
 particular class,subclass,or implements a particular interface.
 instanceof  checks the
 */
