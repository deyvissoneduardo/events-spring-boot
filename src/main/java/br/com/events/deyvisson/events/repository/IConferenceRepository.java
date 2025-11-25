package br.com.events.deyvisson.events.repository;

import br.com.events.deyvisson.events.model.Conference;
import org.springframework.data.repository.ListCrudRepository;

public interface IConferenceRepository extends ListCrudRepository<Conference, Integer> {
}
