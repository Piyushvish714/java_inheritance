public class Student {
    String Name;
    int RollNo;
    String Department;
    char section;

    static String CollegeName="KIET";

    public void display(){
        System.out.println("The Name of the student is" + Name + "\n" + "Roll no :" + RollNo + "\n" + "Department :" + Department + "\n" + "Section : " + section + "\n" + "College : " + CollegeName );
    }
}
public class Test {
    public static void main(){
        Student student1=new Student();
        Student student2=new Student();

        student1.Name="Praveer";
        student1.Department="CSE Ai";
        student1.RollNo=69;
        student1.section='c';

        student1.display();
        public class Student{
            Student s1 = new Student(5, "praveer", "AI", 'c')
        }
        }
    }

}