import java.util.ArrayList;
import java.util.List;

final class Student{
    private final List<String> subjects;

    public Student(List<String> subjects){
        this.subjects=new ArrayList<>(subjects);
    }

    public List<String> getSubjects() {
        return new ArrayList<>(subjects);
    }
}

public class Custom_Immutable_class {

    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("Abc");

        Student s = new Student(list);

        List<String> recevied = s.getSubjects();
        recevied.add("xyz");
        System.out.println(s.getSubjects());
    }

}
