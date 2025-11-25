package br.com.events.deyvisson.events.repository;

import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.model.SubscripitionID;
import br.com.events.deyvisson.events.model.Subscription;
import br.com.events.deyvisson.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ISubscriptionRepository extends ListCrudRepository<Subscription, SubscripitionID> {
    List<Subscription> findAllByIdUser(User user);
    List<Subscription> findAllByIdSession(Session session);
}
