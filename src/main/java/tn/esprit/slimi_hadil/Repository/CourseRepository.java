package tn.esprit.slimi_hadil.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.slimi_hadil.entities.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
