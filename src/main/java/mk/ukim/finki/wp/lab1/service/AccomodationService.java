package mk.ukim.finki.wp.lab1.service;

import mk.ukim.finki.wp.lab1.model.Accomodation;
import mk.ukim.finki.wp.lab1.model.Category;
import mk.ukim.finki.wp.lab1.model.Host;
import mk.ukim.finki.wp.lab1.model.State;

import java.util.List;
import java.util.Optional;

public interface AccomodationService {
    List<Accomodation> findAll();
    Optional<Accomodation> findById(Long id);
    Accomodation save(String name, Category category, Host host, Integer numRooms, State state);
    Accomodation update(Long id, String name, Category category, Host host, Integer numRooms, State state);
    void deleteById(Long id);
    Accomodation markAsRented(Long id);
}
