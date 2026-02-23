package tn.esprit.slimi_hadil.services.implementations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.slimi_hadil.Repository.SubscriptionRepository;
import tn.esprit.slimi_hadil.entities.Subscription;
import tn.esprit.slimi_hadil.services.interfaces.ISubscriptionServices;

import java.util.List;

@AllArgsConstructor
@Service
public class SubscriptionServicesImpl implements ISubscriptionServices {

    private final SubscriptionRepository subscriptionRepository;

    @Override
    public List<Subscription> retrieveAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    @Override
    public Subscription addSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription updateSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription retrieveSubscription(Long idSubscription) {
        return subscriptionRepository.findById(idSubscription).orElse(null);
    }

    @Override
    public void deleteSubscription(Long idSubscription) {
        subscriptionRepository.deleteById(idSubscription);
    }
}
