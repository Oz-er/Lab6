import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class StudentManagementSystem {
    public static void main(String[] args){
        ArrayList<Student> list = new ArrayList<Student>();

        Student s1= new Student(1,"a","CSE");
        Student s2= new Student(2,"b","CSE");
        Student s3= new Student(3,"c","IIT");
        Student s4= new Student(4,"d","IIT");
        Student s5= new Student(5,"e","MATH");

        Student s6= new Student(1,"a","CSE");
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);


        for(Student s : list){
            System.out.println(s.toString());
        }


        HashSet<Student>set=new HashSet<>();



        //literally adding the object

        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);
        set.add(s5);
        set.add(s1);

        //after adding duplicate element
        System.out.println("Elements in HashSet : "+ set);
        //will not print s1




        //not adding object. have to compare the key(id)
        set.add(new Student(1,"a","CSE"));
        System.out.println("Elements in HashSet : "+ set); // would've printed with the new object again



        Student checkStudent=new Student(2,"b","CSE");
        boolean isEnrollerd = set.contains(checkStudent);

        if(isEnrollerd ==true){
            System.out.println(checkStudent.studentId+checkStudent.studentName+" IS ENROLLED");
        }
        else{
            System.out.println("NOT ENROLLED");
        }


        for (Student student : set) {
            System.out.println(student.toString());
        }


        HashMap <Integer,Student> studentMap = new HashMap<>();

        for(Student s : list){
            studentMap.put(s.getStudentID(),s);
        }


        int searchID= 3;

        Student found = studentMap.get(searchID);

        if(found!=null){
            System.out.println("\n"+"the student you searched for is below"+"\n"+found.toString());
        }
        else{
            System.out.println("student not found");
        }

    }

}
