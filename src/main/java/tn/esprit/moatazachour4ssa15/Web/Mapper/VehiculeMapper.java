package tn.esprit.moatazachour4ssa15.Web.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeRequestDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeResponseDTO;
import tn.esprit.moatazachour4ssa15.Web.DTO.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AgenceMapper.class, EquipementMapper.class})
public interface VehiculeMapper {

    @Mapping(source = "idVehicule", target = "idVehicule")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "statut", target = "statut")
    @Mapping(source = "agence", target = "agence")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDTO toResponseDto(Vehicule vehicule);

    List<VehiculeResponseDTO> toResponseDtoList(List<Vehicule> vehicules);

    @Mapping(source = "idVehicule", target = "idVehicule")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorie", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO request);
}
