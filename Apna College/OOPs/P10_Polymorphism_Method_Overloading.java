class Calculator{
    int add(int a, int b)
    {
        return a+b;
    }

int add(int a, int b, int c)
    {
        return a+b+c;
    }

float add(float a, float b)
    {
        return a+b;
    }
}

public class P10_Polymorphism_Method_Overloading{
    public static void main(String[] args){
        Calculator calc = new Calculator();

        System.out.println(calc.add(2,3));
        System.out.println(calc.add(2,3,5));
        System.out.println(calc.add((float)2.0,(float)3.5));
    }    
}