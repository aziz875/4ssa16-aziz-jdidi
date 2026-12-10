package tn.esprit.autoloc.service;

import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehicule {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Long id ,Vehicule vehicule);
    void deleteVehicule(Long id);
    Vehicule getById(Long id);
    List<Vehicule> findAll();
    Vehicule assignToAgence(Long idVehicule , Long idAgence);
    Vehicule assignToEquipement(Long idVehicule , Long idEquipement);
    Vehicule UnassignToEquipements(Long idVehicule , Long idEquipement);
    Vehicule UnassignToAgence(Long idVehicule , Long idAgence);
    Vehicule assignToReservation(Long idVehicule , Long idReservation);
    Vehicule UnassignToReservation(Long idVehicule , Long idReservation);
    VehiculeDTO getVehiculeID(Long id);
    VehiculeDTO addVehicule(VehiculeDTO dto);
    VehiculeResponseDTO findByIdDto(Long id);
    List<VehiculeResumeDTO> findAllResumes();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    List<VehiculeResumeDTO> findVehiculesByMarque(String marque);
    List<VehiculeResumeDTO> findVehiculesByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findVehiculesByTarifRange(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findVehiculesByModeleKeyword(String motCle);
    List<VehiculeResumeDTO> findVehiculesByCategories(List<CategorieVehicule> categories);
    boolean isImmatriculationUsed(String immatriculation);
    long countVehiculesByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTopThreeCheapest();
    List<VehiculeResumeDTO> findVehiculesByAgence(Long agenceId);
    List<VehiculeResumeDTO> findVehiculesWithoutAgence();
    List<VehiculeResumeDTO> findVehiculesByAgencyCity(String ville);
    List<VehiculeResumeDTO> findVehiculesByEquipment(String libelle);
    List<VehiculeResumeDTO> findVehiculesWithAtLeastNEquipments(long n);
    List<VehiculeResumeDTO> findVehiculesReservedByClient(Long clientId);
    List<VehiculeResumeDTO> findVehiculesNeverReserved();
    List<VehiculeResumeDTO> findVehiculesInMaintenanceOn(LocalDate date);
    List<NbVehiculesAgenceDTO> countVehiculesByAgency();
    List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie , BigDecimal min , BigDecimal max);
    List<Vehicule> ListesVehiculesReserves(String Email);
    //une methoode qui est planifiee pas de type input/output donc void
    void  alert();

}