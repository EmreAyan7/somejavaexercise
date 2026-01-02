class Animal {
    void sound() {
        System.out.println("Animal makes a sound");

    }

}
 class Dog extends Animal {

void sound() {
    System.out.println("havhavhav");
   }
 }

 public class oop2 {
    public static void main (String[] args ){

     Animal a1 = new Dog();
     a1.sound();

    }
 }
