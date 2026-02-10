package db;

import model.entities.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StudentDb {

    private final  List<Student> studentList;

    public StudentDb() {
        studentList = new ArrayList<>() {{
            add(new Student(
                    "Siveter", Student.Gender.MALE, LocalDate.now().minusYears(21)
            ));
            add(new Student(
                    "Pong", Student.Gender.MALE, LocalDate.of(2006, 11, 25)
            ));
            add(new Student(
                    "Otdg", Student.Gender.MALE, LocalDate.now().minusYears(20)
            ));
        }};

    }

    public List<Student> getStudentList() {
        return studentList;
    }
}
