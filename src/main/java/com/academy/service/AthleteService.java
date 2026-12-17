package com.academy.service;

import com.academy.model.Athlete;
import com.academy.repo.IAthleteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AthleteService implements IAthleteService
{
    @Autowired
    private IAthleteRepo repo;

    @Override
    public List<Athlete> getAllAthlete() {
        return repo.findAll();
    }

    @Override
    public void saveAthlete(Athlete athlete)
    {
         repo.save(athlete);
         System.out.println(athlete.getId());
    }


    @Override
    public Athlete getAthleteById(Integer id)
    {
        Optional<Athlete> byId = repo.findById(id);
        if (byId.isPresent())
        {
            return byId.get(); // returns Athlete
        }
        else
        {
            return null;
        }
    }

    @Override
    public void deleteAthleteById(Integer id)
    {
         repo.deleteById(id);

    }


}




