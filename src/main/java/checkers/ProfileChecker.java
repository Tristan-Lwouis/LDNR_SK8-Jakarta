/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package checkers;

import entities.Skater;
import jakarta.servlet.http.HttpServletRequest;
import org.mindrot.jbcrypt.BCrypt;
import services.ServiceFactory;

/**
 *
 * @author Auriane Mignon
 */
public class ProfileChecker extends FormChecker {

    private static final int MINLENGTHVALUE = 3;

    public ProfileChecker(HttpServletRequest req) {
        super(req, new Skater());
    }

    @Override
    public boolean checkForm() {

        //Récupérer les données du formulaire
        var password = req.getParameter("current-password");
        var newPassword = req.getParameter("new-password");
        var confirm = req.getParameter("confirm-new-password");

        //Créer un Service pour le skater
        var skaterService = ServiceFactory.getSkaterService();

        //Récupérer la session et le skater en session
        var session = req.getSession();
        var skater = (Skater) session.getAttribute("skater");

        //récupérer le mdp actuel hashé du skater en session
        String currentPassword = skaterService.read(skater.getEmail()).getPassword();

        // Vérifier la validité des données
        if (!BCrypt.checkpw(password, currentPassword)) {//vérifier que l'ancien mot de passe est celui de l'utilisateur en session
            errors.put("currentPassword", "Le mot de passe est incorrect");
            System.out.println("Le mot de passe est incorrect");
        }

        if (!confirm.equals(newPassword)) {//vérifier que le nouveau mot de passe est = à la confirmation
            errors.put("newPassword", "Absence de correspondance");
            errors.put("confirmPassword", "Absence de correspondance");
            System.out.println("Absence de correspondance entre le nouveau mot de passe et la confirmation");
        }

        if (newPassword.length() < MINLENGTHVALUE) {
            errors.put("newPasswordLength", "Le nouveau mot de passe doit comprendre au moins " + MINLENGTHVALUE + " caractères");
        }

        // Renvoi vrai s'il n'y pas d'erreur sinon faux.
        System.out.println("Aucune erreur dans le formulaire : " + errors.isEmpty());
        return errors.isEmpty();
    }


}
