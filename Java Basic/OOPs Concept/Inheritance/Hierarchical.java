//Hierarchical inheritance
class People{
    int number=100;
    int men=60;
    int women=40;
    void WelcomeMessage(){
        System.out.println("It is our pleasure to welcome you all.");
    }
    void details(){
        System.out.println("A crowd of "+ number +" people.");
    }
}

class Male extends People{
    void m_details(){
        System.out.println(men +" Men are present.");
    }
}

class Female extends People{
    void f_details(){
        System.out.println(women+" Women are present.");
    }
}

public class Hierarchical {
    public static void main(String[] args) {

        System.out.println("*********Male details**********");
        Male m1=new Male();
        m1.WelcomeMessage();
        m1.details();
        m1.m_details();

        System.out.println("\n*********Female details**********");
        Female f1=new Female();
        f1.WelcomeMessage();
        f1.details();
        f1.f_details();
    }
}
