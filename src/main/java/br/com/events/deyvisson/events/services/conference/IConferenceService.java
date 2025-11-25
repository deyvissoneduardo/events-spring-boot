package br.com.events.deyvisson.events.services.conference;

import br.com.events.deyvisson.events.model.Conference;

import java.util.List;

public interface IConferenceService {
    public Conference createConference(Conference conference);
    public Conference findConferenceById(Integer id);
    public List<Conference> findAllConferences();
}
