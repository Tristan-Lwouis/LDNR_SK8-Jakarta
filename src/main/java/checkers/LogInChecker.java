package checkers;
/**
 *
 * @author Tristan Regnier
 */

import entities.Skater;
import jakarta.servlet.http.HttpServletRequest;
import org.mindrot.jbcrypt.BCrypt;
import services.ServiceFactory;

public class LogInChecker extends FormChecker<Skater> {

    //ATTRIBUTS
    private static final int MIN_PWD_SIZE = 3;

    //CONSTRUCTEUR
    public LogInChecker(HttpServletRequest req) {super(req, new Skater());}

    //MÉTHODES
    @Override
    public boolean checkForm() {

        //Récupérer les données du formulaire
        var email = req.getParameter("email");
        var pwd = req.getParameter("password");

        //Bof prcq ça donne une indication à l'utilisateur si ce n'est pas lui ?
        // Vérifier la validité du mail
//        if (!(email.contains("@"))) { // e-mail invalide
//            errors.put("email", "L'adresse mail est incorrecte");
//            System.out.println("L'adresse mail est incorrecte");
            var skater = ServiceFactory.getSkaterService().read(email);
        if (skater == null || !BCrypt.checkpw(pwd, skater.getPassword())) {
            errors.put("email", "Les paramètres de connexion sont incorrects");
            errors.put("password", "Les paramètres de connexion sont incorrects");
            System.out.println("Les paramètres de connexion sont incorrects");
        }

        // Vérification du statut
        if (skater != null && errors.isEmpty()) {
            if (skater.getStatusSkater() != 0) {
                errors.put("statusSkater", "Votre compte a été désactivé ou supprimé");
                System.out.println("Connexion refusée : statusSkater = " + skater.getStatusSkater());
            } else {
                objet = skater;
            }
        }

        //Bof prcq ça donne une indication à l'utilisateur si ce n'est pas lui ?
//        if (pwd.length() < MIN_PWD_SIZE) {
//            errors.put("passwordLength", "Doit faire au moins " + MIN_PWD_SIZE + " caractères");
//            System.out.println("Le mot de passe doit faire au moins " + MIN_PWD_SIZE);
//        }
        // Renvoi vrai s'il n'y pas d'erreur sinon faux.
        System.out.println("Aucune erreurs dans le formulaire : " + errors.isEmpty());
        return errors.isEmpty();
    }

}

