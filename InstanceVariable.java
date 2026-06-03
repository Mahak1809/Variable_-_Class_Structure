public class InstanceVariable {
    int a = 10;
    int b = 20;

    void sum(){
        int c = a + b;
        System.out.println("Sum of a and b : "+c);
    }
    public static void main(String args[]){
         InstanceVariable obj = new InstanceVariable();
         obj.sum();
    }
}
