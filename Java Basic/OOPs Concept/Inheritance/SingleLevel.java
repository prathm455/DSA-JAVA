//Single Inheritance
class Student{
    void age(){
        System.out.println("My age is 21.");
    }
}

class SingleLevel extends Student{

    void name(){
        System.out.println("My name is Prathmesh Mane");
    }
    public static void main(String[] args) {
        SingleLevel s1=new SingleLevel();
        s1.name();
        s1.age();
    }
}