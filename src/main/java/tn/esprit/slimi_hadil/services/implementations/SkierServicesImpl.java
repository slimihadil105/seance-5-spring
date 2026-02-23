package tn.esprit.slimi_hadil.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.slimi_hadil.Repository.SkierRepository;
import tn.esprit.slimi_hadil.entities.Skier;
import tn.esprit.slimi_hadil.services.interfaces.ISkierServices;

import java.util.List;

@AllArgsConstructor
@Service
public class SkierServicesImpl implements ISkierServices {

    private final SkierRepository skierRepository;

    @Override
    public List<Skier> retrieveAllSkiers() {
        return skierRepository.findAll();
    }

    @Override
    public Skier addSkier(Skier skier) {
        return skierRepository.save(skier);
    }

    @Override
    public Skier updateSkier(Skier skier) {
        return skierRepository.save(skier);
    }

    @Override
    public Skier retrieveSkier(Long idSkier) {
        return skierRepository.findById(idSkier).orElse(null);
    }

    @Override
    public void deleteSkier(Long idSkier) {
        skierRepository.deleteById(idSkier);
    }
}
