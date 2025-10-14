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

        // Vérifier la validité du mail
        if (!email.contains("@")) { // e-mail invalide
            errors.put("email", "L'adresse mail est incorrecte");
            System.out.println("L'adresse mail est incorrecte");
        } else {
            var skater = ServiceFactory.getSkaterService().read(email);
            if (skater == null || !BCrypt.checkpw(pwd, skater.getPassword())) { // pas d'utilisateur en DB ou pas le bon mot de passe
                errors.put("email", "Cet utilisateur n'existe pas ou le mot de passe est erroné");
                System.out.println("Cet utilisateur n'existe pas ou le mot de passe est erroné");
            } else { // Si il existe dans la BDD :
                objet = skater;
            }
        }
        if (pwd.length() < MIN_PWD_SIZE) {
            errors.put("password", "Doit faire au moins " + MIN_PWD_SIZE + " caractères");
            System.out.println("Le mot de passe doit faire au moins " + MIN_PWD_SIZE);
        }
        // Renvoi vrai s'il n'y pas d'erreur sinon faux.
        System.out.println("Aucune erreurs dans le formulaire : " + errors.isEmpty());
        return errors.isEmpty();
    }
}

