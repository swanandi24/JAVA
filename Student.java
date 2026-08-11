//Question 1
public class Student {
    int roll;
    String name;
    String dept;

    Student(){
        roll = 0;
        name = "Default Student";
        dept = "Default Department";
    }
    Student(int r, String n, String d){
        roll = r;
        name = n;
        dept = d;
    }
    Student(Student obj){
        roll = obj.roll;
        name = obj.name;
        dept = obj.dept;
    }
    void display(){
        System.out.println(roll);
        System.out.println(name);
        System.out.println(dept);

    }

    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student(2, "Sejal", "CSE");
        Student s3 = new Student (s2);
        s1.display();
        s2.display();
        s3.display();
    }
}
