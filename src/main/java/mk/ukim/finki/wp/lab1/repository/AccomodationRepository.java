package mk.ukim.finki.wp.lab1.repository;

import mk.ukim.finki.wp.lab1.model.Accomodation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccomodationRepository extends JpaRepository<Accomodation, Long> {
}
