
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehicule;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "VéhiculesAziz", description = "Gestion : Véhicule")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehicule iVehicule;

    @GetMapping
    public List<VehiculeResumeDTO> findAllResumes() {
        return iVehicule.findAllResumes();
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehicule.create(dto));
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findVehiculesByMarque(@PathVariable String marque) {
        return iVehicule.findVehiculesByMarque(marque);
    }

    @GetMapping("/recherche/categorie-statut/{categorie}/{statut}")
    public List<VehiculeResumeDTO> findVehiculesByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return iVehicule.findVehiculesByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findVehiculesByTarifRange(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return iVehicule.findVehiculesByTarifRange(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findVehiculesByModeleKeyword(@PathVariable String motCle) {
        return iVehicule.findVehiculesByModeleKeyword(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findVehiculesByCategories(
            @PathVariable List<CategorieVehicule> categories) {
        return iVehicule.findVehiculesByCategories(categories);
    }

    @GetMapping("/recherche/immatriculation-existe/{immatriculation}")
    public boolean isImmatriculationUsed(@PathVariable String immatriculation) {
        return iVehicule.isImmatriculationUsed(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/count")
    public long countVehiculesByStatut(@PathVariable StatutVehicule statut) {
        return iVehicule.countVehiculesByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTopThreeCheapest() {
        return iVehicule.findTopThreeCheapest();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findVehiculesByAgence(@PathVariable Long agenceId) {
        return iVehicule.findVehiculesByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findVehiculesWithoutAgence() {
        return iVehicule.findVehiculesWithoutAgence();
    }

    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findVehiculesByAgencyCity(@PathVariable String ville) {
        return iVehicule.findVehiculesByAgencyCity(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findVehiculesByEquipment(@PathVariable String libelle) {
        return iVehicule.findVehiculesByEquipment(libelle);
    }

    @GetMapping("/equipements/minimum/{n}")
    public List<VehiculeResumeDTO> findVehiculesWithAtLeastNEquipments(@PathVariable long n) {
        return iVehicule.findVehiculesWithAtLeastNEquipments(n);
    }

    @GetMapping("/reserves/client/{clientId}")
    public List<VehiculeResumeDTO> findVehiculesReservedByClient(@PathVariable Long clientId) {
        return iVehicule.findVehiculesReservedByClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findVehiculesNeverReserved() {
        return iVehicule.findVehiculesNeverReserved();
    }

    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findVehiculesInMaintenanceOn(@PathVariable LocalDate date) {
        return iVehicule.findVehiculesInMaintenanceOn(date);
    }

    @GetMapping("/agences/nombre-vehicules")
    public List<NbVehiculesAgenceDTO> countVehiculesByAgency() {
        return iVehicule.countVehiculesByAgency();
    }

    // 1. Ajouter un véhicule
    @Operation(summary = "Ajouter un véhicule")
    @PostMapping("/add")
    public Vehicule createVehicule(
            @RequestBody Vehicule vehicule) {

        return iVehicule.addVehicule(vehicule);
    }

    // 2. Afficher un véhicule par ID
    @Operation(summary = "Afficher un véhicule par ID")
    @GetMapping("/{idVehicule}")
    public VehiculeResponseDTO afficherVehicule(
            @PathVariable("idVehicule") Long idVehicule) {

        return iVehicule.findByIdDto(idVehicule);
    }

    // 3. Modifier un véhicule
    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/update/{idVehicule}")
    public Vehicule modifierVehicule(
            @PathVariable("idVehicule") Long idVehicule,
            @RequestBody Vehicule vehicule) {

        return iVehicule.updateVehicule(idVehicule, vehicule);
    }

    // 4. Supprimer un véhicule
    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{idVehicule}")
    public void supprimerVehicule(
            @PathVariable("idVehicule") Long idVehicule) {

        iVehicule.deleteVehicule(idVehicule);
    }

    // 5. Afficher tous les véhicules
    @Operation(summary = "Afficher tous les véhicules")
    @GetMapping("/getAll")
    public List<Vehicule> afficherVehicules() {
        return iVehicule.findAll();
    }

    // 6. Affecter un véhicule à une agence
    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/{idAgence}")
    public Vehicule assignToAgence(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idAgence") Long idAgence) {

        return iVehicule.assignToAgence(idVehicule, idAgence);
    }
    @PutMapping("/assignToEquipement/{idVehicule}/{idEquipement}")
    Vehicule assignToEquipement(@PathVariable("idVehicule") Long idVehicule,@PathVariable("idEquipement") Long idEquipement){
        return iVehicule.assignToEquipement(idVehicule, idEquipement);
    }
    @PutMapping("/unassign/{idVehicule}/{idEquipement}")
    Vehicule unassignToEquipement(@PathVariable("idVehicule") Long idVehicule,@PathVariable("idEquipement") Long idEquipement){
        return iVehicule.UnassignToEquipements(idVehicule,idEquipement);
    }
    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    public Vehicule unassignToAgence(
            @PathVariable("idVehicule") Long idVehicule,
            @PathVariable("idAgence") Long idAgence) {

        return iVehicule.UnassignToAgence(idVehicule, idAgence);
    }
    @PutMapping("/assignToReservation/{idVehicule}/{idReservation}")
    Vehicule assignToReservation(@PathVariable("idVehicule") Long idVehicule,@PathVariable("idReservation") Long idReservation){
        return iVehicule.assignToReservation(idVehicule, idReservation);
    }
    @PutMapping("/unassign/{idVehicule}/{idReservation}")
    Vehicule unassignToReservation(@PathVariable("idVehicule") Long idVehicule,@PathVariable("idReservation") Long idReservation){
        return iVehicule.UnassignToReservation(idVehicule,idReservation);
    }
    @PostMapping("/addDTO")
    public VehiculeDTO createVehiculeDTO(@Valid @RequestBody VehiculeDTO dto) {
        return iVehicule.addVehicule(dto);
    }
    @GetMapping("Getv/{idVehicule}")
    VehiculeDTO afficherVehiculeID( @PathVariable Long idVehicule){
        return iVehicule.getVehiculeID(idVehicule);
    }
    @GetMapping("ListByCategorie/'{categorie}'")
    public List<Vehicule> getVehiculeParCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehicule.getVehiculeParCategorie(categorie);
    }
    @GetMapping("ListByCategorieAndTarif/{categorie}/{min}/{max}")
    public List<Vehicule> afficherVehiculeCatTarif(@PathVariable CategorieVehicule categorie , BigDecimal min ,BigDecimal max) {
        return iVehicule.getVehiculeParCatAndTarif(categorie,min,max);
    }
    @GetMapping("/ListerVehiculesRes/{Email}")
    List<Vehicule> listerVehiculeRes(@PathVariable String Email){
        return iVehicule.ListesVehiculesReserves(Email);
    }


}