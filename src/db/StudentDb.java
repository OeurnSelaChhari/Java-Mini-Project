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
                    "YuuEii", Student.Gender.MALE, LocalDate.now().minusYears(21)
            ));
            add(new Student(
                    "Chhari", Student.Gender.MALE, LocalDate.of(2006, 11, 25)
            ));
            add(new Student(
                    "Somnang", Student.Gender.FEMALE, LocalDate.of(2004, 3, 14)
            ));
            add(new Student(
                    "Dara", Student.Gender.MALE, LocalDate.now().minusYears(22)
            ));
            add(new Student(
                    "Kimly", Student.Gender.FEMALE, LocalDate.of(2005, 7, 9)
            ));
            add(new Student(
                    "Ratanak", Student.Gender.MALE, LocalDate.of(2003, 12, 1)
            ));
            add(new Student(
                    "Monlik", Student.Gender.FEMALE, LocalDate.now().minusYears(19)
            ));
            add(new Student(
                    "Sak", Student.Gender.MALE, LocalDate.of(2002, 5, 20)
            ));
            add(new Student(
                    "Syto", Student.Gender.FEMALE, LocalDate.of(2006, 1, 30)
            ));
            add(new Student(
                    "Hak", Student.Gender.MALE, LocalDate.now().minusYears(23)
            ));
            add(new Student(
                    "Pheak", Student.Gender.FEMALE, LocalDate.of(2004, 10, 5)
            ));
            add(new Student(
                    "Pich", Student.Gender.MALE, LocalDate.of(2001, 8, 18)
            ));
        }};

    }

    public List<Student> getStudentList() {
        return studentList;
    }
}
