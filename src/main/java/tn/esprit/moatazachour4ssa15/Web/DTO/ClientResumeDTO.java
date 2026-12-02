package tn.esprit.moatazachour4ssa15.Web.DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientResumeDTO {
    Long idClient;
    String nom;
    String prenom;
}
