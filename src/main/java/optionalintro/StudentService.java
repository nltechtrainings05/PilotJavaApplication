package optionalintro;

import java.util.Optional;

public class StudentService {

    public Optional<Student> findStudent(int id){
        if(id==101){
            return Optional.ofNullable(new Student("Akash", 25));
        }
        return Optional.empty();
    }

    static void main() {
        StudentService service = new StudentService();
        Optional<Student> optionalStudent = service.findStudent(105);
        if(optionalStudent.isPresent()){
            System.out.println(optionalStudent.get().getName());
        } else{
            System.out.println("Student not found");
        }

    }
}
