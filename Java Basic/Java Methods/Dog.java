//Method Overriding
class Animal{
    void sound(){
        System.out.println("Animal sound is coming.");
    }
}
public class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks.");
        super.sound();
    }

    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.sound();
    }
}
