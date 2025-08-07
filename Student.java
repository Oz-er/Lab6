import java.util.Objects;

public class Student {
    int studentId;
    String studentName;
    String major;

    public Student(int studentId,String studentName,String major){
        this.studentId=studentId;
        this.studentName=studentName;
        this.major=major;
    }

    public int  getStudentID(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public String getMajor(){
        return major;
    }
    @Override
    public boolean equals(Object obj){
        if(this==obj)return true;
        if(!(obj instanceof Student)){
            return false;
        }
        Student student =(Student)obj;

        if(studentId != student.getStudentID()){
            return false;
        }

        return true;
    }



    @Override
    public int hashCode() {
        return Objects.hash(studentId, studentName);
    }

    public String toString(){
        return studentId+" "+studentName+" "+major;
    }




}
