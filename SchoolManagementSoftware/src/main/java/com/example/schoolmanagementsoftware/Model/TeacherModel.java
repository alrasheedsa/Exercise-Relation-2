package com.example.schoolmanagementsoftware.Model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "teacher")
public class TeacherModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(40) not null")
    private String name;

    @Column(columnDefinition = "int not null")
    private Integer age;

    @Column(columnDefinition = "varchar(50) not null", unique = true)
    private String email;

    @Column(columnDefinition = "decimal(10,2) not null")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private AddressModel address;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private List<CourseModel> courses;
}