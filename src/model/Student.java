package model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@ToString

public class Student {

    private Long id;
    private String fullName;
    private LocalDate dateOfBirth;
}
