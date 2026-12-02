package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import tn.esprit.moatazachour4ssa15.Domain.Employee;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = AgenceMapper.class)
public interface EmployeMapper {

    EmployeDTO toDto(Employee employee);

    List<EmployeDTO> toDtoList(List<Employee> employees);
}
