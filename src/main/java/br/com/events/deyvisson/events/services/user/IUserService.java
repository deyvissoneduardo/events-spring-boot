package br.com.events.deyvisson.events.services.user;

import br.com.events.deyvisson.events.model.User;

import java.util.List;

public interface IUserService {
    public User save(User user);
    public List<User> findAllUsers();
    public User findUserById(Integer id);
}
