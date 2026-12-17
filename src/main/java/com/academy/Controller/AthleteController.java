package com.academy.Controller;

import com.academy.model.Athlete;
import com.academy.service.IAthleteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AthleteController
{
    @Autowired
    private IAthleteService athleteService;

    @GetMapping({"/", "/athletes"})
    public String atheletes(Model model)
    {
        List<Athlete> service = athleteService.getAllAthlete();
        model.addAttribute("athletes", service);
        return "athlete-list";

    }

    @GetMapping("/add-athlete")
    public String filldetail(Model model)
    {
        Athlete athlete = new Athlete();
        model.addAttribute("athlete", athlete);
        return "athlete-form";
    }

    @PostMapping("/save")
    public String saveAthlete(@ModelAttribute("athlete") Athlete athlete)
    {
        athleteService.saveAthlete(athlete);
        return "redirect:/athletes";
    }


    @GetMapping("/edit/{id}")
    public String editAthlete(@PathVariable("id") Integer id, Model model)
    {
        Athlete athlete = athleteService.getAthleteById(id);
        model.addAttribute("athlete", athlete);
        return "athlete-form";
    }


    @GetMapping("/delete/{id}")
    public String deleteAthlete(@PathVariable("id") Integer id) {
        athleteService.deleteAthleteById(id);
        return "redirect:/athletes";
    }

}
