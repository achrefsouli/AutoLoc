package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.ReservationService;
import tn.esprit.autoloc.web.dto.DtoMapper;
import tn.esprit.autoloc.web.dto.ReservationDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/Reservation")
public class ReservationController {
    private final ReservationService reservationService;
    private final DtoMapper dtoMapper;
    public ReservationController(ReservationService reservationService, DtoMapper dtoMapper) {
        this.reservationService = reservationService;
        this.dtoMapper = dtoMapper;
    }
    @PostMapping("/add")
    public Reservation addReservation(@Valid @RequestBody ReservationDto reservationDto) {
        return reservationService.saveReservation(dtoMapper.toEntity(reservationDto));
    }
    @GetMapping("/getAll")
    public List<Reservation> getAllReservations() {
        return reservationService.findAllReservations();
    }
    @GetMapping("/get/{idReservation}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long idReservation) {
        return reservationService.findReservationById(idReservation)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/update/{idReservation}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long idReservation, @Valid @RequestBody ReservationDto reservationDto) {
        if (!reservationService.existsReservationById(idReservation)) {
            return ResponseEntity.notFound().build();
        }
        Reservation reservation = dtoMapper.toEntity(reservationDto);
        reservation.setIdReservation(idReservation);
        return ResponseEntity.ok(reservationService.updateReservation(reservation));
    }
    @DeleteMapping("/delete/{idReservation}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long idReservation) {
        if (!reservationService.existsReservationById(idReservation)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        reservationService.deleteReservationById(idReservation);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/dateDebutApres/{date}")
    public List<Reservation> findReservationsDateDebutApres(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findReservationsDateDebutApres(date);
    }

    @GetMapping("/dateFinAvant/{date}")
    public List<Reservation> findReservationsDateFinAvant(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findReservationsDateFinAvant(date);
    }

    @GetMapping("/byClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/countByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
