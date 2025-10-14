/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package checkers;

import entities.Trick;
import jakarta.servlet.http.HttpServletRequest;

/**
 *
 * @author Auriane Mignon
 */
public class newTrickChecker extends FormChecker<Trick> {

    private static final int MINLENGTHVALUE = 3;
    private static final String URLSTART = "https://";

    //Constructeur
    public newTrickChecker(HttpServletRequest req) {
        super(req, new Trick());
    }

    @Override
    public boolean checkForm() {

        //Récupérer les données du formulaire
        var title = req.getParameter("titre");
        System.out.println("Le titre du trick = " + req.getParameter("titre"));
        var description = req.getParameter("description");
        var videoUrl = req.getParameter("video-url");

        // Vérifier la validité des données
        if (title.length() < MINLENGTHVALUE) { // longueur du titre invalide
            errors.put("title", "Le titre doit comprendre au moins " + MINLENGTHVALUE + " caractères");
            System.out.println("Le titre doit comprendre au moins " + MINLENGTHVALUE + " caractères");
        }

        if (description.length() < MINLENGTHVALUE) { // longueur de la description
                errors.put("description", "La description doit comprendre au moins " + MINLENGTHVALUE + " caractères");
            System.out.println("Le description doit comprendre au moins " + MINLENGTHVALUE + " caractères");
            }

        if (!videoUrl.startsWith(URLSTART)) {
            errors.put("videoUrl", "L'url de la video doit débuter par : " + URLSTART);
            System.out.println("L'url doit commencer par " + URLSTART);
        }

        // Renvoi vrai s'il n'y pas d'erreur sinon faux.
        System.out.println("Aucune erreurs dans le formulaire : " + errors.isEmpty());
        return errors.isEmpty();
    }
}
