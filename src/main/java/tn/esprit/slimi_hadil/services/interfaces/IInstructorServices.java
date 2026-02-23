package tn.esprit.slimi_hadil.services.interfaces;

import java.util.List;

import tn.esprit.slimi_hadil.entities.Instructor;

public interface IInstructorServices {

    List<Instructor> retrieveAllInstructors();

    Instructor addInstructor(Instructor instructor);

    Instructor updateInstructor(Instructor instructor);

    Instructor retrieveInstructor(Long idInstructor);

    void deleteInstructor(Long idInstructor);
}

