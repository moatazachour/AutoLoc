package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.moatazachour4ssa15.Domain.RoleEmploye;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeDTO {
    Long idEmploye;
    String nom;
    String prenom;
    RoleEmploye role;
    AgenceResumeDTO agence;
}
