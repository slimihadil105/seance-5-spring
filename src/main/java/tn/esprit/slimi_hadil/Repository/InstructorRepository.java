package tn.esprit.slimi_hadil.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.slimi_hadil.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
