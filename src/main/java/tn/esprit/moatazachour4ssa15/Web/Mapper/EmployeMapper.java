package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Employee;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.EmployeResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = AgenceMapper.class)
public interface EmployeMapper {

    @Mapping(source = "idEmploye", target = "idEmploye")
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "role", target = "role")
    @Mapping(source = "agence", target = "agence")
    EmployeResponseDTO toResponseDto(Employee employee);

    List<EmployeResponseDTO> toResponseDtoList(List<Employee> employees);

    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "role", target = "role")
    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employee toEntity(EmployeRequestDTO request);
}
