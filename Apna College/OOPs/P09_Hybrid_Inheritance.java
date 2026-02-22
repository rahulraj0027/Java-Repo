class Animal{
    String color;
    int eyes;

    void eat(){
        System.out.println("Eating...");
    }
}

class Fish extends Animal{
    void swim(){
        System.out.println("Swimming...");
    }
}

class Bird extends Animal{
    void fly(){
        System.out.println("Flying...");
    }
}

class Mammal extends Animal{
    void walks(){
        System.out.println("Walking...");
    }
}


class Tuna extends Fish{
    void ptanahi(){
        System.out.println("pta nahi...");
    }
}

class Shark extends Fish{
    void Large(){
        System.out.println("Very Large Size...");
    }
}

class Peacock extends Bird{
    void fins(){
        System.out.println("Very Much Fins...");
    }
}

class Dog extends Mammal{
    void Bark(){
        System.out.println("Dog Barks...");
    }
}

class Cat extends Mammal{
    void Meow(){
        System.out.println("Cat Meow...");
    }
}

class Human extends Mammal{
    void Talks(){
        System.out.println("Human Talks...");
    }
}

public class P09_Hybrid_Inheritance{
    public static void main(String[] args){
        Shark s1 = new Shark();
        s1.eat();
        Dog d1 = new Dog();
        d1.Bark();

    }
}