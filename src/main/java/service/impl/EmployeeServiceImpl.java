
package service.impl;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.Employee;
import repository.EmployeeRepository;
import service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeServiceImpl(
            EmployeeRepository repository,
            EmployeeMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponse createEmployee(
            EmployeeCreateRequest request
    ) throws EmployeeException {

        Employee employee =
                mapper.fromEmployeeCreateRequest(request);

        Employee savedEmployee =
                repository.save(employee);

        return mapper.toEmployeeRespone(savedEmployee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees()
            throws EmployeeException {

        List<Employee> employees =
                repository.findAll();

        if (employees.isEmpty()) {
            throw new EmployeeException(
                    "No data yet."
            );
        }

        return employees.stream()
                .map(mapper::toEmployeeRespone)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id)
            throws EmployeeException {

        return repository.findAll()
                .stream()
                .filter(emp -> emp.getId().equals(id))
                .map(mapper::toEmployeeRespone)
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException(
                                "Employee Not Found"
                        )
                );
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeCreateRequest request) throws EmployeeException {

        Employee employee = repository.findAll()
                .stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException(
                                "Employee Not Found"
                        )
                );

        employee.setFirstName(
                request.firstName()
        );

        employee.setLastName(
                request.lastName()
        );

        employee.setSalary(
                request.salary()
        );

        employee.setHireDate(
                request.hireDate()
        );

        Employee updatedEmployee =
                repository.update(employee);

        return mapper.toEmployeeRespone(
                updatedEmployee
        );
    }

    @Override
    public void deleteEmployee(Long id) throws EmployeeException {

        Employee employee = repository.findAll()
                .stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(
                        () -> new EmployeeException(
                                "Employee Not Found"
                        )
                );

        repository.deleteById(
                employee.getId()
        );
    }


}