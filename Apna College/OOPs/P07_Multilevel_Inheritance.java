class Animal{
    String color;

    void eat(){
        System.out.println("Eating...");
    }
}

class Mammal extends Animal{
    int legs;
}

class Dog extends Mammal{
    String breed;
}

public class P07_Multilevel_Inheritance{
    public static void main(String[] args){
        Dog d1 = new Dog();
        d1.eat();
        d1.legs = 4;
        d1.breed = "Dobby";

        System.out.println(d1.legs);
        System.out.println(d1.breed);
    }
}