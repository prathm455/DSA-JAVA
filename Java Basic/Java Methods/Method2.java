//Type 2: Parameters, no return value
public class Method2 {

    void sum(int a,int b){
        System.out.println("Sum of two number: "+(a+b));
    }

    public static void main(String[] args) {
        Method2 m2=new Method2();
        m2.sum(10,20);
    }
}
