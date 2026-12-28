//Multilevel inheritance
class Branch{
    void b_details(){
        System.out.println("Branch: AIML");
        System.out.println("Intake: 180");
    }
}

class College extends Branch{
    void clg_details(){
        System.out.println("KIT College of Engg, Kolhapur");
    }
}

class MultiLevel extends College{

    public static void main(String[] args) {
        MultiLevel m1=new MultiLevel();
        m1.b_details();
        m1.clg_details();

    }
    
}
