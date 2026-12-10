package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapping;
import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "agenceNom", source = "agence.nom")
    @Mapping(target = "equipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatricule")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "immatricule", source = "immatriculation")
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }

    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "tarif", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toLegacyDto(Vehicule vehicule);
    @Mapping(target = "immatricule", ignore = true)
    @Mapping(target = "marque", ignore = true)
    @Mapping(target = "modele", ignore = true)
    @Mapping(target = "tarifJournalier", source = "tarif")
    @Mapping(target = "agence.nom", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);
}