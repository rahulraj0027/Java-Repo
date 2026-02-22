//Parent / Base Class
class Animal{
    String color;

    void eat(){
        System.out.println("Eating...");

    }
    void breathe(){
        System.out.println("Breathing...");
    }
    
}

//Child / Derived Class
class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("Swimming...");
    }
}

public class P06_InheritanceExample{
    public static void main(String[] args){
        Fish f1 = new Fish();
        Animal a1 = new Animal();
        f1.swim();
        f1.eat();
        // a1.swim();
        a1.eat();
    }

}
