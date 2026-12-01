package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Employee;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IEmployeeRepository;
import tn.esprit.moatazachour4ssa15.Services.IEmployeeService;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeService implements IEmployeeService {

    private final IEmployeeRepository employeeRepository;

    @Override
    public Employee create(Employee Employee) {
        validate(Employee);
        return employeeRepository.save(Employee);
    }

    @Override
    public Employee getById(Long id) {

        return employeeRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Employee", id));
    }

    @Override
    public Employee update(Employee Employee) {
        getById(Employee.getIdEmploye());
        validate(Employee);
        return employeeRepository.save(Employee);
    }

    @Override
    public void delete(Long id) {
        employeeRepository.delete(getById(id));
    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    private void validate(Employee employee) {
        if (employee.getNom() == null || employee.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé est obligatoire");
        }
        if (employee.getAgence() == null) {
            throw new IllegalArgumentException("L'agence de l'employé est obligatoire");
        }
    }
}
