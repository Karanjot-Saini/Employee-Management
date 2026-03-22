package com.grewal.store.electric.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.grewal.store.electric.annotations.EmployeeRoleValidation;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

    private Long id;
    @NotNull
    @Min(value=18,message="Age cannot be less then 18")
    @Max(value=80,message ="Age cannot be more then 80")
    private Integer age;

    @NotBlank (message="Required field")
    private String name;

    @NotBlank(message = "Email of the employee cannot be blank")
    @Email(message = "Email should be valid")
    private String email;
    private LocalDate dateOfJoining;
    @JsonProperty("isActive")
    private Boolean isActive;
    @EmployeeRoleValidation
    private  String role;

//    @Pattern(regexp="^/(ADMIN|USER)$",message = "Role of Employee can be USER or ADMIN")
//    private  String role;
//
//    public EmployeeDto() {
//    }
//
//    public EmployeeDto(Integer age, Long id, String name, String email, LocalDate dateOfJoining, Boolean isActive) {
//        this.age = age;
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.dateOfJoining = dateOfJoining;
//        this.isActive = isActive;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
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
}
