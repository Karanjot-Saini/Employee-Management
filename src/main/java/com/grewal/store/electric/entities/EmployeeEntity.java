package com.grewal.store.electric.entities;




import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="employees")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer age;

    private String name;
    private String email;
    private LocalDate dateOfJoining;
   @JsonProperty("isActive")
    private Boolean isActive;

//    public EmployeeEntity() {
//    }
//
//    @Override
//    public String toString() {
//        return "EmployeeEntity{" +
//                "id=" + id +
//                ", age=" + age +
//                ", name='" + name + '\'' +
//                ", email='" + email + '\'' +
//                ", dateOfJoining=" + dateOfJoining +
//                ", isActive=" + isActive +
//                '}';
//    }
//
//    public EmployeeEntity(Long id, Integer age, String name, String email, Boolean isActive, LocalDate dateOfJoining) {
//        this.id = id;
//        this.age = age;
//        this.name = name;
//        this.email = email;
//        this.isActive = isActive;
//        this.dateOfJoining = dateOfJoining;
//    }
//
//    public Integer getAge() {
//        return age;
//    }
//
//    public void setAge(Integer age) {
//        this.age = age;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public LocalDate getDateOfJoining() {
//        return dateOfJoining;
//    }
//
//    public void setDateOfJoining(LocalDate dateOfJoining) {
//        this.dateOfJoining = dateOfJoining;
//    }
//
//    public Boolean getActive() {
//        return isActive;
//    }
//
//    public void setActive(Boolean active) {
//        isActive = active;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
}
