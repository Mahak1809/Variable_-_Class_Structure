public class AnimalClass {
    String name;
    String breed;
    String color;

    public void Animal_Appearance(String name,String breed,String color){
          this.name = name;
          this.breed = breed;
          this.color = color;
    }

    public void display(){
        System.out.println("Name : "+name);
        System.out.println("Breed : "+breed);
        System.out.println("Color : "+color);
    }

    public void bark(){
        System.out.println("Dog is barking");
    }

    public static void main(String args[]){
        AnimalClass dog = new AnimalClass();
        dog.Animal_Appearance("Tommy","husky","Black and White");
        dog.display();
        dog.bark();

     }
}
