package org.hibernate.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.enums.Gender;

import java.util.ArrayList;
import java.util.List;


@Data
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "First_Name", nullable = false)
    private String firstName;

    @Column(name = "Last_Name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(name = "City", nullable = false)
    private String city;

    @Column(name = "State", nullable = false)
    private String state;

    @Column(name = "Mobile_Number", nullable = false,unique = true,length = 10)
    private String mobileNumber;

    @Column(name = "Email_ID", nullable = false)
    private String emailId;


    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY,orphanRemoval = true,mappedBy = "student")
    private List<Course> courseList= new ArrayList<>();

}