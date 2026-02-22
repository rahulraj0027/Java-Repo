class Animal{
    String color;

    void breathe(){
        System.out.println("Breathing...");
    }

    void eat(){
        System.out.println("Eating...");
    }
}

class Fish extends Animal{
    void swim(){
        System.out.println("Swimming...");
    }
}

class Mammal extends Animal{
    void walk(){
        System.out.println("Walking...");
    }
}

class Snake extends Animal{
    void crawl(){
        System.out.println("Crawling...");
    }
}

public class P08_Hierarchical_Inheritance{
    public static void main(String[] args){
        Fish f1 = new Fish();
        Mammal m1 = new Mammal();
        Snake s1 = new Snake();

        f1.eat();
        s1.crawl();
        m1.color = "Brownie";

        System.out.println(m1.color);

    }
}