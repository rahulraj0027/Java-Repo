public class P03_CopyConstructor{
    public static void main(String[] args){
        Student s1 = new Student();

        s1.name = "Rahul";
        s1.roll = 46;
        s1.password = "@Rah";
        // s1.marks[0] = 50;
        // s1.marks[1] = 60;
        // s1.marks[2] = 70;

        Student s2 = new Student(s1);
        // s2.password = "xyz";


        System.out.println(s2.name);
        System.out.println(s2.roll);
        System.out.println(s2.password);





        // for(int i=0; i<3; i++)
        //     System.out.println(s2.marks[i]);
        
        // s1.marks[0] = 90; // This will also change the s2[0] = 50 to s2[0] = 90

        // System.out.println(s2.marks[0]);
    }
}

class Student{
    int roll;
    String name;
    String password;
    // int[] marks = new int[3];

    Student(Student s1)
    {
        // marks = new int[3];
        this.roll = s1.roll;
        this.name = s1.name;
        // this.marks = s1.marks;
    }

    Student(){
        System.out.println("Constructor called");
    }


}