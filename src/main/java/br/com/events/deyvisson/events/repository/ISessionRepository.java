package br.com.events.deyvisson.events.repository;

import br.com.events.deyvisson.events.model.Session;
import org.springframework.data.repository.ListCrudRepository;

public interface ISessionRepository extends ListCrudRepository<Session, Integer> {
}
