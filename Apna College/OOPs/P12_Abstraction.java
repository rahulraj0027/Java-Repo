abstract class Animal{
    void eat(){
        System.out.println("Eating...");
    }

    abstract void walk();
}

class Horse extends Animal{
    void walk(){
        System.out.println("Walks on 4 legs");
    }
}

class Chicken extends Animal{
    void walk(){
        System.out.println("Walks on 2 legs");
    }
}

public class P12_Abstraction{
    public static void main(String[] args){
        Horse h = new Horse();
        h.eat();
        h.walk();

        Chicken c = new Chicken();
        c.eat();
        c.walk();

        // Animal a = new Animal(); //Will Give Error because Animal is Abstract class, so iska object nahi bana sakte 
    }
}