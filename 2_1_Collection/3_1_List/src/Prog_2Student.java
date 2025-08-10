import java.util.ArrayList;
import java.util.List;

public class Prog_2Student {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<Student>();
        Student obj1 = new Student(145,"Gopal",345678);
        Student obj2 = new Student(145,"Gopal",345678);
        Student obj3 = new Student(145,"Gopal",345678);

        studentList.add(obj1);
        studentList.add(obj2);
        studentList.add(obj3);

        for (Student x:studentList){
            System.out.println(x);
        }
    }
}


class Student{
    int rollNo;
    String name;
    int phoneNo;

    public Student(int rollNo, String name, int phoneNo) {
        this.rollNo = rollNo;
        this.name = name;
        this.phoneNo = phoneNo;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", phoneNo=" + phoneNo +
                '}';
    }
}

/*

    ->studentList =    stud1 ,stud2,stud3

 */