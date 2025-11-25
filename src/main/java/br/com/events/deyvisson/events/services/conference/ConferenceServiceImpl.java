package br.com.events.deyvisson.events.services.conference;

import br.com.events.deyvisson.events.exception.NotFoundExeption;
import br.com.events.deyvisson.events.model.Conference;
import br.com.events.deyvisson.events.repository.IConferenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements IConferenceService {

    private IConferenceRepository repository;
    public ConferenceServiceImpl(IConferenceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Conference createConference(Conference conference) {
        return repository.save(conference);
    }

    @Override
    public Conference findConferenceById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundExeption("Confernecia not found"));
    }

    @Override
    public List<Conference> findAllConferences() {
        return repository.findAll();
    }
}
