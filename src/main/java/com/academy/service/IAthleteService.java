package com.academy.service;

import com.academy.model.Athlete;

import java.util.List;
import java.util.Optional;

public interface IAthleteService
{

    List<Athlete> getAllAthlete();

    void saveAthlete(Athlete athlete);

    Athlete getAthleteById(Integer id);

    void deleteAthleteById(Integer id);

}
