package fr.eni.demo.controller;

import fr.eni.demo.bll.FormateurService;
import fr.eni.demo.bo.Formateur;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/formateurs")
public class FormateurController {
    private FormateurService formateurService;
    /* Ajout constructeur par défaut pour distrinction de l'instanciation */
    public FormateurController(FormateurService  formateurService) {
        this.formateurService = formateurService;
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
            String emailFormateur, Model model) {
        Formateur formateur = formateurService.findByEmail(emailFormateur);
        model.addAttribute("formateur", formateur);
        return "view-formateur-detail";
    }

    @PostMapping("/detail")
    public String mettreAJourFormateur(@RequestParam(required = true) String email,
                                       @RequestParam(required = true) String nom,
                                       @RequestParam(required = true) String prenom) {
        System.out.println("Les paramètres : " + email + " " + nom + " " + prenom);
        return "view-formateurs";
    }

    //Pour utiliser le membre required = false
    //Il faut mettre les 2 url supportées
    @GetMapping({"/detail/variable/", "/detail/variable/{email}"})
    public String detailFormateurParVariable(
            @PathVariable(name = "email", required = false) String emailFormateur) {
        //Il n'est pas possible de passer une valeur par défaut si la variable n'existe pas dans URL
        //Il est possible de le faire par codage en testant null
        if(emailFormateur == null) {
            emailFormateur = "coach@campus-eni.fr";
        }
        System.out.println("La variable - " + emailFormateur);
        return "view-formateurs";
    }
}
