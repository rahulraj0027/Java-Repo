public class P11_Polymorphism_Method_Overriding{
    public static void main(String[] args){
        Deer d = new Deer();

        d.eat();
    }
}

class Animal{
    void eat(){
        System.out.println("Eats Anything");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("Eats Grass");
    }
}