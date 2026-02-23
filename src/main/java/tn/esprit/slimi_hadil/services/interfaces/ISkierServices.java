package tn.esprit.slimi_hadil.services.interfaces;

import tn.esprit.slimi_hadil.entities.Skier;

import java.util.List;

public interface ISkierServices {

    List<Skier> retrieveAllSkiers();

    Skier addSkier(Skier skier);

    Skier updateSkier(Skier skier);

    Skier retrieveSkier(Long idSkier);

    void deleteSkier(Long idSkier);
}

