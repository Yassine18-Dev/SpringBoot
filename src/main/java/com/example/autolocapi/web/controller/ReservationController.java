
package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.ReservationRequestDto;
import com.example.autolocapi.dto.ReservationResponseDto;
import com.example.autolocapi.dto.ClientStatistiqueDto;

import com.example.autolocapi.service.ReservationDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationDtoService service;

    // ================= CRUD =================

    @GetMapping
    public List<ReservationResponseDto> getAll() {

        return service.getAll();
    }

    @GetMapping("/{id}")
    public ReservationResponseDto getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDto create(
            @Valid @RequestBody ReservationRequestDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ReservationResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequestDto dto) {

        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        service.delete(id);
    }

    // ================= KEYWORDS =================

    @GetMapping("/recherche/debut-apres")
    public List<ReservationResponseDto> rechercherDebutApres(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return service.rechercherDebutApres(date);
    }

    @GetMapping("/recherche/fin-avant")
    public List<ReservationResponseDto> rechercherFinAvant(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return service.rechercherFinAvant(date);
    }

    // ================= JPQL =================

    // Scenario 2 : Reservations d'un client

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getByClient(
            @PathVariable Long idClient) {

        return service.getByClient(idClient);
    }

    // Scenario 4 : Nombre de reservations par client

    @GetMapping("/statistiques/par-client")
    public List<ClientStatistiqueDto> countReservationsByClient() {

        return service.countReservationsByClient();
    }
}
