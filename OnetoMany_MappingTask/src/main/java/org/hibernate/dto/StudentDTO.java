package org.hibernate.dto;

import lombok.Data;
import org.hibernate.enums.Gender;

import java.util.List;

@Data
public class StudentDTO {
    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private List<CourseDTO> courseDTOList;


}
