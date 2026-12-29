class Person{
    void displayName(){
        System.out.println("I am Prathmesh Suresh Mane");
    }
}

class Student extends Person{
    void attendClass(){
        System.out.println("Student attend the class.");
    }
}

interface  sportPerson{
    void playSports();
}



public class TeachingAssistant extends Student implements sportPerson{
    @Override
    public void playSports(){
        System.out.println("Student is playing cricket.");
    }


    public static void main(String[] args) {
        TeachingAssistant t1=new TeachingAssistant();
        t1.displayName();
        t1.attendClass();
        t1.playSports();
    }
}
