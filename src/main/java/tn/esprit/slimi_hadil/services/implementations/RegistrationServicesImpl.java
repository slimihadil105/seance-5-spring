package tn.esprit.slimi_hadil.services.implementations;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import tn.esprit.slimi_hadil.Repository.RegistrationRepository;
import tn.esprit.slimi_hadil.entities.Registration;
import tn.esprit.slimi_hadil.services.interfaces.IRegistrationServices;


@AllArgsConstructor
@Service
public class RegistrationServicesImpl implements IRegistrationServices {

    private final RegistrationRepository registrationRepository;

    @Override
    public List<Registration> retrieveAllRegistrations() {
        return registrationRepository.findAll();
    }

    @Override
    public Registration addRegistration(Registration registration) {
        return registrationRepository.save(registration);
    }

    @Override
    public Registration updateRegistration(Registration registration) {
        return registrationRepository.save(registration);
    }

    @Override
    public Registration retrieveRegistration(Long idRegistration) {
        return registrationRepository.findById(idRegistration).orElse(null);
    }

    @Override
    public void deleteRegistration(Long idRegistration) {
        registrationRepository.deleteById(idRegistration);
    }
}

