package tn.esprit.moatazachour4ssa15.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.moatazachour4ssa15.Domain.Agence;
import tn.esprit.moatazachour4ssa15.Domain.Employee;
import tn.esprit.moatazachour4ssa15.Exception.ResourceNotFoundException;
import tn.esprit.moatazachour4ssa15.Repositories.IAgenceRepository;
import tn.esprit.moatazachour4ssa15.Repositories.IEmployeeRepository;
import tn.esprit.moatazachour4ssa15.Services.IEmployeeService;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.Mapper.EmployeMapper;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeService implements IEmployeeService {

    private final IEmployeeRepository employeeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeResponseDTO create(EmployeRequestDTO request) {
        validate(request);

        Employee employee = employeMapper.toEntity(request);
        employee.setAgence(findAgence(request.getIdAgence()));

        return employeMapper.toResponseDto(employeeRepository.save(employee));
    }

    @Override
    public EmployeResponseDTO getById(Long id) {
        return employeMapper.toResponseDto(findEntity(id));
    }

    @Override
    public EmployeResponseDTO update(Long id, EmployeRequestDTO request) {
        Employee employee = findEntity(id);
        validate(request);

        employee.setNom(request.getNom());
        employee.setPrenom(request.getPrenom());
        employee.setRole(request.getRole());
        employee.setAgence(findAgence(request.getIdAgence()));

        return employeMapper.toResponseDto(employeeRepository.save(employee));
    }

    @Override
    public void delete(Long id) {
        employeeRepository.delete(findEntity(id));
    }

    @Override
    public List<EmployeResponseDTO> getAll() {
        return employeMapper.toResponseDtoList(employeeRepository.findAll());
    }

    private Employee findEntity(Long id) {
        return employeeRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Employee", id));
    }

    private Agence findAgence(Long idAgence) {
        return agenceRepository.findById(idAgence).orElseThrow(() ->
                new ResourceNotFoundException("Agence", idAgence));
    }

    private void validate(EmployeRequestDTO request) {
        if (request.getNom() == null || request.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé est obligatoire");
        }
        if (request.getIdAgence() == null) {
            throw new IllegalArgumentException("L'agence de l'employé est obligatoire");
        }
    }
}
