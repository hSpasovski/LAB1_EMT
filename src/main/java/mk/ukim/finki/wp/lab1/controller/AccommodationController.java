package mk.ukim.finki.wp.lab1.controller;

import mk.ukim.finki.wp.lab1.dto.AccommodationDto;
import mk.ukim.finki.wp.lab1.model.Accomodation;
import mk.ukim.finki.wp.lab1.model.Category;
import mk.ukim.finki.wp.lab1.model.Host;
import mk.ukim.finki.wp.lab1.model.State;
import mk.ukim.finki.wp.lab1.repository.HostRepository;
import mk.ukim.finki.wp.lab1.service.AccomodationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccomodationService accomodationService;
    private final HostRepository hostRepository;

    public AccommodationController(AccomodationService accomodationService, HostRepository hostRepository) {
        this.accomodationService = accomodationService;
        this.hostRepository = hostRepository;
    }

    @GetMapping
    public List<AccommodationDto> getAll() {
        return accomodationService.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccommodationDto> getById(@PathVariable Long id) {
        Optional<Accomodation> accomodation = accomodationService.findById(id);
        return accomodation.map(a -> ResponseEntity.ok(toDto(a)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public AccommodationDto create(@RequestBody AccommodationRequest request) {
        Host host = hostRepository.findById(request.getHostId()).orElseThrow(() -> new RuntimeException("Host not found"));
        Accomodation accomodation = accomodationService.save(
                request.getName(),
                request.getCategory(),
                host,
                request.getNumRooms(),
                request.getState()
        );
        return toDto(accomodation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccommodationDto> update(@PathVariable Long id, @RequestBody AccommodationRequest request) {
        try {
            Host host = hostRepository.findById(request.getHostId()).orElseThrow(() -> new RuntimeException("Host not found"));
            Accomodation accomodation = accomodationService.update(
                    id,
                    request.getName(),
                    request.getCategory(),
                    host,
                    request.getNumRooms(),
                    request.getState()
            );
            return ResponseEntity.ok(toDto(accomodation));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            accomodationService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/rent")
    public ResponseEntity<AccommodationDto> markAsRented(@PathVariable Long id) {
        try {
            Accomodation accomodation = accomodationService.markAsRented(id);
            return ResponseEntity.ok(toDto(accomodation));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    private AccommodationDto toDto(Accomodation accomodation) {
        return new AccommodationDto(
                accomodation.getId(),
                accomodation.getName(),
                accomodation.getCategory(),
                accomodation.getHost() != null ? accomodation.getHost().getId() : null,
                accomodation.getNumRooms(),
                accomodation.getState(),
                accomodation.getRented()
        );
    }

    public static class AccommodationRequest {
        private String name;
        private Category category;
        private Long hostId;
        private Integer numRooms;
        private State state;

        // getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Category getCategory() {
            return category;
        }

        public void setCategory(Category category) {
            this.category = category;
        }

        public Long getHostId() {
            return hostId;
        }

        public void setHostId(Long hostId) {
            this.hostId = hostId;
        }

        public Integer getNumRooms() {
            return numRooms;
        }

        public void setNumRooms(Integer numRooms) {
            this.numRooms = numRooms;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }
    }
}
