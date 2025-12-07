package com.amarsi.IntroToSpringBoot.Start.services;

import com.amarsi.IntroToSpringBoot.Start.dto.EmployeeDTO;
import com.amarsi.IntroToSpringBoot.Start.entities.EmployeeEntity;
import com.amarsi.IntroToSpringBoot.Start.exceptions.ResourceNotFoundException;
import com.amarsi.IntroToSpringBoot.Start.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> getEmployeeById(Long empId) {
//        Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(empId);
//        return employeeEntity.map(employee -> modelMapper.map(employee, EmployeeDTO.class));

        return employeeRepository.findById(empId).map(employee -> modelMapper.map(employee, EmployeeDTO.class));
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities=employeeRepository.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeDTO addEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity toSaveEntry = modelMapper.map(inputEmployee, EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity= employeeRepository.save(toSaveEntry);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }


    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO) {
        isEmployeeExist(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO,EmployeeEntity.class);
        if(employeeRepository.findById(employeeId).isPresent()){
            employeeEntity.setId(employeeId);
        }
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity,EmployeeDTO.class);

    }

    public void isEmployeeExist(Long employeeId) {
        boolean exists= employeeRepository.existsById(employeeId);
        if(!exists) throw new ResourceNotFoundException("Employee not found with id: "+employeeId);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        isEmployeeExist(employeeId);
        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        isEmployeeExist(employeeId);
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();

        BeanWrapper wrapper = new BeanWrapperImpl(employeeEntity);
        updates.forEach(wrapper::setPropertyValue);

        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }
}
