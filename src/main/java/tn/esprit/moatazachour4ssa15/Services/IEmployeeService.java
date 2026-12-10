package tn.esprit.moatazachour4ssa15.Services;

import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeResponseDTO;

import java.util.List;

public interface IEmployeeService {
    EmployeResponseDTO create(EmployeRequestDTO request);
    EmployeResponseDTO getById(Long id);
    EmployeResponseDTO update(Long id, EmployeRequestDTO request);
    void delete(Long id);
    List<EmployeResponseDTO> getAll();
}
