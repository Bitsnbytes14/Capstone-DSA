package inheritance;

public class puppy extends animal{
    void weep() {
        System.out.println("puppy weeps")
    }

    public static void main(string[] args) {
        puppy obj = new puppy();
        obj.weep();
        obj.eat();
        obj.bark();

    }
}

