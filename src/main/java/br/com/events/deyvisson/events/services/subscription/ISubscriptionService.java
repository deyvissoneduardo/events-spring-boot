package br.com.events.deyvisson.events.services.subscription;

import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.model.Subscription;
import br.com.events.deyvisson.events.model.User;

import java.util.List;

public interface ISubscriptionService {
    public Subscription save(Subscription subscription);

    public List<Subscription> findAllByUser(User user);

    public List<Subscription> findAllBySession(Session session);
}
