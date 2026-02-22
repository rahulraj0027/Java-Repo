public class P05_CopyConstructorWithDeepCopy{
    public static void main(String[] args){
        Student s1 = new Student();

        s1.name = "Rahul";
        s1.roll = 46;
        s1.password = "@Rah";
        s1.marks[0] = 50;
        s1.marks[1] = 60;
        s1.marks[2] = 70;

        Student s2 = new Student(s1);
        s2.password = "xyz";

        for(int i=0; i<3; i++)
            System.out.println(s2.marks[i]);
        
        s1.marks[0] = 90; // This will also change the s2[0] = 50 to s2[0] = 90

        System.out.println(s2.marks[0]);
    }
}

class Student{
    int roll;
    String name;
    String password;
    int[] marks = new int[3];

    Student(Student x)
    {
        marks = new int[3]; // <---- Ye optional hai because upar class me marks array already bana hua hai... so constructor ke andar banane ki jarurt nahi hai....
        this.roll = x.roll;
        this.name = x.name;
        // this.marks = x.marks;  // <----- isse shallow copy ban jata hai....

        for(int i=0; i<marks.length; i++)
            this.marks[i] = x.marks[i]; // <----- isse deep copy ban jata hai...
    }

    Student(){
        System.out.println("Constructor called");
    }

    ~Student(){
        
    }


}