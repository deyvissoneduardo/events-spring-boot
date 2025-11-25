package br.com.events.deyvisson.events.services.session;

import br.com.events.deyvisson.events.exception.NotFoundExeption;
import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.repository.ISessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionServiceImpl implements ISessionService {
    private ISessionRepository repository;

    public SessionServiceImpl(ISessionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Session save(Session session) {
        return repository.save(session);
    }

    @Override
    public Session findSessionById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundExeption("Session not found"));
    }

    @Override
    public List<Session> findAllSessions() {
        return repository.findAll();
    }
}
