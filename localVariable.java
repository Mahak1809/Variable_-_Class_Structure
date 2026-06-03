public class localVariable {

    void sum(){
        int a = 10;
        int b = 30;
        int c = a + b;
        System.out.println("Sum of a and b is "+c);
    }
    public static void main(String args[]){
         localVariable obj = new localVariable();
         obj.sum();
    }
}
