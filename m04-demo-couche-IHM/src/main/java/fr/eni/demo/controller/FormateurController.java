package fr.eni.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/formateurs")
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

    @GetMapping("/detail")
    public String detailFormateurParParametre(
            @RequestParam(name = "email", required = false, defaultValue = "coach@campus-eni.fr")
            String emailFormateur) {
        System.out.println("Le paramètre - " + emailFormateur);
        return "view-formateur-detail";
    }

    @PostMapping("/detail")
    public String mettreAJourFormateur(@RequestParam(required = true) String email,
                                       @RequestParam(required = true) String nom,
                                       @RequestParam(required = true) String prenom) {
        System.out.println("Les paramètres : " + email + " " + nom + " " + prenom);
        return "view-formateurs";
    }

}
