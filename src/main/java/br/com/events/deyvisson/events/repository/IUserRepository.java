package br.com.events.deyvisson.events.repository;

import br.com.events.deyvisson.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

public interface IUserRepository extends ListCrudRepository<User, Integer> {
}
