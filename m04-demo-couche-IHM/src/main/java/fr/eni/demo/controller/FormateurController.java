package fr.eni.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/formateur")
public class FormateurController {

    /* Ajout constructeur par défaut pour distrinction de l'instanciation */
    public FormateurController() {
        System.out.println("Constructor");
    }

    /* Méthode pour la route par défaut */
    @GetMapping
    public String afficherFormateurs(){
        System.out.println("Nous chargerons la liste des formateurs dans une autre démonstration");
        return "view-formateurs";
    }


}
