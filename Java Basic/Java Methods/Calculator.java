//Method Overloading
public class Calculator {
    
    int add(int a,int b){
        return a+b;
    }

    int add(int a,int b,int c){
        return a+b+c;
    }

    double add(double a,int b,double c){
        return a+b+c;
    }


    public static void main(String[] args) {
        Calculator c1=new Calculator();

        System.out.println("Sum of 10+20: "+c1.add(10,20));
        System.out.println("Sum of 10+20+30: "+c1.add(10,20,30));
        System.out.println("Sum of 10.5+20+30.7: "+c1.add(10.5,25,30.7));

    }
}
