package br.com.events.deyvisson.events.services.subscription;

import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.model.Subscription;
import br.com.events.deyvisson.events.model.User;
import br.com.events.deyvisson.events.repository.ISubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SubscriptionServiceImpl implements ISubscriptionService{

    private final ISubscriptionRepository repository;

    public SubscriptionServiceImpl(ISubscriptionRepository repository) {
        this.repository = repository;
    }


    @Override
    public Subscription save(Subscription subscription) {
        subscription.setCreatedAt(LocalDateTime.now());
        subscription.setUniqueID(UUID.randomUUID().toString());
        return repository.save(subscription);
    }

    @Override
    public List<Subscription> findAllByUser(User user) {
        return repository.findAllByIdUser(user);
    }

    @Override
    public List<Subscription> findAllBySession(Session session) {
        return repository.findAllByIdSession(session);
    }
}
