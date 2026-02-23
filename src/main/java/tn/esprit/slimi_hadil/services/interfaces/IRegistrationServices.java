package tn.esprit.slimi_hadil.services.interfaces;

import tn.esprit.slimi_hadil.entities.Registration;

import java.util.List;
import tn.esprit.slimi_hadil.entities.Registration;

public interface IRegistrationServices {

    List<Registration> retrieveAllRegistrations();

    Registration addRegistration(Registration registration);

    Registration updateRegistration(Registration registration);

    Registration retrieveRegistration(Long idRegistration);

    void deleteRegistration(Long idRegistration);
}

