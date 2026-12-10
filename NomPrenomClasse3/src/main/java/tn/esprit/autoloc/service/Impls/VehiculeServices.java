package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.IVehicule;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Slf4j //on void la permission pour afficher des choses au log (tracabilité)
@Service
@RequiredArgsConstructor // injecter la dépondance (le whiling )
public class VehiculeServices implements IVehicule {
    private final IVehiculeRepository iVehiculeRepository;// bel final
    private final IAgenceRepository iAgenceRepository;
    private  final IEquipementRepository iEquipementRepository;
    private  final IReservationRepository iReservationRepository;
    private final VehiculeMapper vehiculeMapper;


    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Long id ,Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iVehiculeRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    public List<Vehicule> findAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findByIdDto(Long id) {
        Vehicule vehicule = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule not found with id " + id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAllResumes() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (iVehiculeRepository.existsByImmatricule(dto.immatriculation())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette immatriculation est déjà utilisée");
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence not found with id " + dto.agenceId()));
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByTarifRange(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByModeleKeyword(String motCle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isImmatriculationUsed(String immatriculation) {
        return iVehiculeRepository.existsByImmatricule(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countVehiculesByStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTopThreeCheapest() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByAgence(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesWithoutAgence() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByAgencyCity(String ville) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesByEquipment(String libelle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesWithAtLeastNEquipments(long n) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesReservedByClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesNeverReserved() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findVehiculesInMaintenanceOn(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> countVehiculesByAgency() {
        return iVehiculeRepository.compterParAgence();
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence= iAgenceRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("agence not found"));
        //affectation
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence= iAgenceRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("agence not found"));
        //Déaffectation
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }
    @Override
    public Vehicule assignToReservation(Long idVehicule, Long idReservation) {
        Vehicule vehicule = getById(idVehicule);
        Reservation reservation = iReservationRepository.findById(idReservation).orElseThrow(()-> new EntityNotFoundException("Reservation not found"));
        vehicule.getReservations().add(reservation);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToReservation(Long idVehicule, Long idReservation) {
        Vehicule vehicule = getById(idVehicule);
        Reservation reservation = iReservationRepository.findById(idReservation).orElseThrow(()-> new EntityNotFoundException("Reservation not found"));
        //Déaffectation
        vehicule.setReservations(null);
        return iVehiculeRepository.save(vehicule);
    }@Override
    public VehiculeDTO getVehiculeID(Long id) {
        Vehicule vehicule = iVehiculeRepository.findById(id).orElseThrow(null);
        return vehiculeMapper.toLegacyDto(vehicule);
    }@Override
    public VehiculeDTO addVehicule(VehiculeDTO dto) {
        Agence agence = iAgenceRepository.findByNom(dto.getNomAgence()).orElseThrow(()-> new EntityNotFoundException("Agence not found"));
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        return vehiculeMapper.toLegacyDto(iVehiculeRepository.save(vehicule));
    }@Override
    public List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie){
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie , min , max) ;
    }

    @Override
    public List<Vehicule> ListesVehiculesReserves(String Email) {
        return iVehiculeRepository.afficherVehiculeReserves(Email);
    }

    @Override
    //@Scheduled(fixedRate = 60000) //methode planifier 1min = 60000
    @Scheduled(cron = "0 30 8 * * 1 ")
    public void alert() {
        log.info("alert planifiée");
    }


}