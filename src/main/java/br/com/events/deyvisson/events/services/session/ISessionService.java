package br.com.events.deyvisson.events.services.session;

import br.com.events.deyvisson.events.model.Conference;
import br.com.events.deyvisson.events.model.Session;

import java.util.List;

public interface ISessionService {
    public Session save(Session session);
    public Session  findSessionById(Integer id);
    public List<Session> findAllSessions();
}
