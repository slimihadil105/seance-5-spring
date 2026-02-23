package tn.esprit.slimi_hadil.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.slimi_hadil.entities.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}

