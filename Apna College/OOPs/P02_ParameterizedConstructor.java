public class P02_ParameterizedConstructor{
    public static void main(String[] args){
        Student s1 = new Student("Rahul");
        Student s2 = new Student();
        System.out.println(s1.name);
    }
}

class Student{
    String name;

    Student(){

    }

    Student(String name)
    {
        this.name = name;
    }
}


