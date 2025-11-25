package br.com.events.deyvisson.events.services.user;

import br.com.events.deyvisson.events.exception.NotFoundExeption;
import br.com.events.deyvisson.events.model.User;
import br.com.events.deyvisson.events.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {

    private IUserRepository repository;

    public UserServiceImpl(IUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        return repository.save(user);
    }

    @Override
    public List<User> findAllUsers() {
        return repository.findAll();
    }

    @Override
    public User findUserById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundExeption("User not found"));
    }
}
