public class StaticVariable {

    static int a = 5;
    static int b = 20;
 public static void main(String args[]){
    StaticVariable obj = new StaticVariable();
    System.out.println("Value of a  : "+a+" and b is : "+b); // directly
    System.out.println(StaticVariable.a); // by classname
    System.out.println(obj.b); // by reference variable
 }   
}
