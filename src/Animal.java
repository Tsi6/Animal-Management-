public class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    final void breathe() {
        System.out.println("Breathing....");
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}
 class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    void sound() {
        System.out.println("Dog barks");
    }

    void display(){
        System.out.println(super.name);
        this.sound();
    }
 }
