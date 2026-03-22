package com.grewal.store.electric.controllers;


import com.grewal.store.electric.dto.EmployeeDto;
import com.grewal.store.electric.services.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path="/employees")
public class EmployeeController {

       private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService=employeeService;
    }

    @PostMapping
    public  EmployeeDto createEmployee(  @RequestBody  @Valid EmployeeDto inputemployeeDto ){
//        System.out.println("Controller DTO: " + inputemployeeDto);
//        System.out.println("DTO age: " + inputemployeeDto.getAge());
//        System.out.println("DTO name: " + inputemployeeDto.getName());
//        System.out.println("DTO email: " + inputemployeeDto.getEmail());
//        System.out.println("DTO active: " + inputemployeeDto.getisActive());
        return employeeService.createEmployee(inputemployeeDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeId(@PathVariable Long id){
         Optional<EmployeeDto> employeeDto=  employeeService.getEmployeeById(id);
         return  employeeDto
                 .map(employeeDto1 -> ResponseEntity.ok(employeeDto1))
                 .orElseThrow(()-> new NoSuchElementException("Employee not found for the given id"));

    }

    @ExceptionHandler(NoSuchElementException.class)
    public  String handleEmployeeNotFound(NoSuchElementException  exception){
        return  "Employee not found";
    }


    @GetMapping
    public List<EmployeeDto> getAllEmployees(){
         return employeeService.getAllEmployees ();
    }

     @PutMapping("/{employeeId}")
     public ResponseEntity<EmployeeDto>  updateEmployee(@PathVariable Long employeeId,
                                                        @RequestBody EmployeeDto employeeDto){
         return ResponseEntity.ok(employeeService.updateEmployee(employeeId,employeeDto));
     }

     @DeleteMapping(path="/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable  Long employeeId){
         boolean gotdeleted = employeeService.deleteEmployeeById(employeeId);
          if(gotdeleted){
              return ResponseEntity.ok(true);
          }
          return ResponseEntity.notFound().build();
     }

     @PatchMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeById(@RequestBody Map<String,Object> updates,
                                                                 @PathVariable Long employeeId){

         EmployeeDto employeeDto = employeeService.updatePartialEmployeeById(employeeId,updates);
         if(employeeDto==null){
             return ResponseEntity.notFound().build();
         }
        return ResponseEntity.ok(employeeDto);
     }

}
