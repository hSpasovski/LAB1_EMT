package mk.ukim.finki.wp.lab1.impl;

import mk.ukim.finki.wp.lab1.model.Accomodation;
import mk.ukim.finki.wp.lab1.model.Category;
import mk.ukim.finki.wp.lab1.model.Host;
import mk.ukim.finki.wp.lab1.model.State;
import mk.ukim.finki.wp.lab1.repository.AccomodationRepository;
import mk.ukim.finki.wp.lab1.repository.HostRepository;
import mk.ukim.finki.wp.lab1.service.AccomodationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AccomodationServiceImpl implements AccomodationService {

    private final AccomodationRepository accomodationRepository;
    private final HostRepository hostRepository;

    public AccomodationServiceImpl(AccomodationRepository accomodationRepository, HostRepository hostRepository) {
        this.accomodationRepository = accomodationRepository;
        this.hostRepository = hostRepository;
    }

    @Override
    public List<Accomodation> findAll() {
        return accomodationRepository.findAll();
    }

    @Override
    public Optional<Accomodation> findById(Long id) {
        return accomodationRepository.findById(id);
    }

    @Override
    public Accomodation save(String name, Category category, Host host, Integer numRooms, State state) {
        Accomodation accomodation = new Accomodation();
        accomodation.setCreatedAt(LocalDateTime.now());
        accomodation.setUpdatedAt(LocalDateTime.now());
        accomodation.setName(name);
        accomodation.setCategory(category);
        accomodation.setHost(host);
        accomodation.setNumRooms(numRooms);
        accomodation.setState(state);
        accomodation.setRented(false);
        return accomodationRepository.save(accomodation);
    }

    @Override
    public Accomodation update(Long id, String name, Category category, Host host, Integer numRooms, State state) {
        Accomodation accomodation = accomodationRepository.findById(id).orElseThrow(() -> new RuntimeException("Accommodation not found"));
        accomodation.setUpdatedAt(LocalDateTime.now());
        accomodation.setName(name);
        accomodation.setCategory(category);
        accomodation.setHost(host);
        accomodation.setNumRooms(numRooms);
        accomodation.setState(state);
        return accomodationRepository.save(accomodation);
    }

    @Override
    public void deleteById(Long id) {
        Accomodation accomodation = accomodationRepository.findById(id).orElseThrow(() -> new RuntimeException("Accommodation not found"));
        if (accomodation.getState() != State.BAD) {
            throw new RuntimeException("Cannot delete accommodation that is not in bad state");
        }
        accomodationRepository.deleteById(id);
    }

    @Override
    public Accomodation markAsRented(Long id) {
        Accomodation accomodation = accomodationRepository.findById(id).orElseThrow(() -> new RuntimeException("Accommodation not found"));
        accomodation.setRented(true);
        accomodation.setUpdatedAt(LocalDateTime.now());
        return accomodationRepository.save(accomodation);
    }
}
