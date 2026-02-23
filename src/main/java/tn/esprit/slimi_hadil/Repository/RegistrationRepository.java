package tn.esprit.slimi_hadil.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.slimi_hadil.entities.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}
