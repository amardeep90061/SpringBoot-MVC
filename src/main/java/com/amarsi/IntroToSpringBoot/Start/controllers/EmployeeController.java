package com.amarsi.IntroToSpringBoot.Start.controllers;


import com.amarsi.IntroToSpringBoot.Start.dto.EmployeeDTO;
import com.amarsi.IntroToSpringBoot.Start.entities.EmployeeEntity;
import com.amarsi.IntroToSpringBoot.Start.exceptions.ResourceNotFoundException;
import com.amarsi.IntroToSpringBoot.Start.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping(path="/employeees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path="/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name="employeeId") Long empId){
        Optional<EmployeeDTO> employeeDTO= employeeService.getEmployeeById(empId);
        return employeeDTO
                .map( employeeDTO1 -> new ResponseEntity<>(employeeDTO1, HttpStatus.OK))
                .orElseThrow(()->new ResourceNotFoundException("Employee not found with id: "+empId));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> addEmployee(@RequestBody @Valid EmployeeDTO inputEmployee){
        EmployeeDTO employeeDTO= employeeService.addEmployee(inputEmployee);
        return new ResponseEntity<>(employeeDTO, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO, @PathVariable Long employeeId){
    return  ResponseEntity.ok(employeeService.updateEmployeeById(employeeId,employeeDTO));
    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId){
        boolean  deleteEmployee= employeeService.deleteEmployeeById(employeeId);
        if(deleteEmployee) return ResponseEntity.ok(true);
        else return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId){
        EmployeeDTO employeeDTO= employeeService.updatePartialEmployeeById(employeeId,updates);
        if(employeeDTO==null) return ResponseEntity.notFound().build();
        else return ResponseEntity.ok(employeeDTO);
    }

}
