package com.grewal.store.electric.services;


import com.grewal.store.electric.dto.EmployeeDto;
import com.grewal.store.electric.entities.EmployeeEntity;
import com.grewal.store.electric.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.util.ReflectionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

     private EmployeeRepository employeeRepository;
     private ModelMapper modelMapper;
     public EmployeeService(EmployeeRepository employeeRepository,ModelMapper modelMapper){
         this.employeeRepository=employeeRepository;
         this.modelMapper=modelMapper;

     }

//     public EmployeeDto getEmployeeById(Long id){
//         EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
//         return modelMapper.map(employeeEntity,EmployeeDto.class);
//
//     }

    public Optional<EmployeeDto> getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class));
    }


    public EmployeeDto createEmployee(EmployeeDto inputemployeeDto) {
        System.out.println("Incoming DTO: " + inputemployeeDto);

        EmployeeEntity toSaveEntity=modelMapper.map(inputemployeeDto,EmployeeEntity.class);
        System.out.println("Entity to save: " + toSaveEntity);
        EmployeeEntity savedEmployeeEntity=employeeRepository.save(toSaveEntity);

        return modelMapper.map(savedEmployeeEntity,EmployeeDto.class);
        }

        public List<EmployeeDto> getAllEmployees() {

            List<EmployeeEntity> employeeEntityList = employeeRepository.findAll();
            return employeeEntityList
                    .stream()
                    .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class))
                    .collect(Collectors.toList());
        }
        boolean employeeExistsById(Long empId){
           return employeeRepository.existsById(empId);

        }

        public EmployeeDto updateEmployee(Long empId,EmployeeDto employeeDto){
           if(employeeExistsById(empId)){
               EmployeeEntity employeeEntity= modelMapper.map(employeeDto,EmployeeEntity.class);
               employeeEntity.setId(empId);
               EmployeeEntity savedEmployeeEntity=employeeRepository.save(employeeEntity);
               return modelMapper.map(savedEmployeeEntity,EmployeeDto.class);
           }
           return null;


        }


    public boolean deleteEmployeeById(Long employeeId) {
        boolean exists=employeeRepository.existsById(employeeId);
        if(!exists){return false;
        }
        employeeRepository.deleteById(employeeId);
        return true;


    }

    public EmployeeDto updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        boolean exists=employeeRepository.existsById(employeeId);
        if(!exists){return null;}
       EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).orElseThrow(()->new RuntimeException("Employee not found"));
        updates.forEach((field,value)->{
            Field fieldToBeUpdated= ReflectionUtils.findField(EmployeeEntity.class,field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated,employeeEntity,value);

        });
        employeeRepository.save(employeeEntity);

        return modelMapper.map(employeeEntity, EmployeeDto.class);

    }
}
