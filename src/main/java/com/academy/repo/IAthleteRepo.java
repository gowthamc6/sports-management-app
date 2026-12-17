package com.academy.repo;


import com.academy.model.Athlete;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAthleteRepo extends JpaRepository<Athlete,Integer>
{

}
