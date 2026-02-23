package tn.esprit.slimi_hadil.services.implementations;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tn.esprit.slimi_hadil.Repository.InstructorRepository;
import tn.esprit.slimi_hadil.entities.Instructor;
import tn.esprit.slimi_hadil.services.interfaces.IInstructorServices;


@AllArgsConstructor
@Service
public class InstructorServicesImpl implements IInstructorServices {

    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> retrieveAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor updateInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor retrieveInstructor(Long idInstructor) {
        return instructorRepository.findById(idInstructor).orElse(null);
    }

    @Override
    public void deleteInstructor(Long idInstructor) {
        instructorRepository.deleteById(idInstructor);
    }
}
