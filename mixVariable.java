public class mixVariable {

     static int a = 10;
    static int b = 5;
    public static void main(String args[]){
       mixVariable obj = new mixVariable();
       obj.a = 20;
       obj.b = 60;
       System.out.println("Value of a : "+a);
       System.out.println("Value of b : "+b);
       mixVariable obj1 = new mixVariable();
       System.out.println("Value of a : "+a);
       System.out.println("Value of b : "+b);
    }
}
