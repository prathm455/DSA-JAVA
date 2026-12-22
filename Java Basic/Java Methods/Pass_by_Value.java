//Java is always pass by value.
public class Pass_by_Value {

    static void change(int x){
        x=100;
        System.out.println("Value of x in method after change:"+x);

    }

    public static void main(String[] args) {
        int x=10;
        change(x);
        System.out.println("Value in main method: "+x);
    }
}
