import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;
    Student(String name,double marks){
        this.name=name;
        this.marks=marks;
    }

    public static void main(String[] args){
        List<Student> list = Arrays.asList(
            new Student("Rohit",80),
            new Student("Karan",60),
            new Student("Neha",90),
            new Student("Asha",76)
        );

        list.stream()
            .filter(s->s.marks>75)
            .sorted((s1,s2)->Double.compare(s1.marks,s2.marks))
            .map(s->s.name)
            .forEach(System.out::println);
    }
}
