//package service;
//
//import dto.EmployeeCreateRequest;
//import dto.EmployeeResponse;
//import exception.EmployeeException;
//
//import java.util.List;
//
//public interface EmployeeService {
//
//    //Crud operation
//    EmployeeResponse createEemployee(EmployeeCreateRequest request)throws EmployeeException;
//
//    List<EmployeeResponse> getAllEmployee() throws EmployeeException;
//
//    EmployeeResponse createEmployee(EmployeeCreateRequest request) throws EmployeeException;
//
//    List<EmployeeResponse> getAllEmployees() throws EmployeeException;
//
//    EmployeeResponse getEmployeeById(Long id) throws  EmployeeException;
//}


package service;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exception.EmployeeException;

import java.util.List;

public interface EmployeeService {

    // CRUD Operations

    EmployeeResponse createEmployee(
            EmployeeCreateRequest request
    ) throws EmployeeException;

    List<EmployeeResponse> getAllEmployees()
            throws EmployeeException;

    EmployeeResponse getEmployeeById(Long id)
            throws EmployeeException;

    ///

    EmployeeResponse updateEmployee(
            Long id , EmployeeCreateRequest request
    ) throws  EmployeeException;

    void deleteEmployee(Long id) throws  EmployeeException;
}
