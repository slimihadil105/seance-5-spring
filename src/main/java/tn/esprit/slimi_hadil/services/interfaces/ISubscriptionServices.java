package tn.esprit.slimi_hadil.services.interfaces;

import tn.esprit.slimi_hadil.entities.Subscription;

import java.util.List;

public interface ISubscriptionServices {

    List<Subscription> retrieveAllSubscriptions();

    Subscription addSubscription(Subscription subscription);

    Subscription updateSubscription(Subscription subscription);

    Subscription retrieveSubscription(Long idSubscription);

    void deleteSubscription(Long idSubscription);
}

