/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jobs;

import entities.Skater;
import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author stag
 */
public class SignUpChecker {

    private Map<String, String> errors;   // Map d'erreurs
    private Skater data;               // user avec données du formulaire
    private HttpServletRequest req;       // Request pour lire les paramètres

    // Constructor
    public SignUpChecker(HttpServletRequest request) {
        this.req = request;
        this.data = new Skater();
        this.errors = new HashMap<>();
    }

    // Validation + persistance
    public void checkForm() {
        // Récupérer les paramètres du formulaire
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirm");

        // Remplir le DTO
        data.setEmail(email);
        data.setPassword(password);
       // data.setConfirm(confirm);

        // Validations
        if (email == null || !email.contains("@")) {
            errors.put("email", "L'email doit contenir '@'.");
        }

        if (password == null || password.length() < 3) {
            errors.put("password", "Le mot de passe doit contenir au moins 3 caractères.");
        }

        if (confirm == null || !confirm.equals(password)) {
            errors.put("confirm", "La confirmation doit être identique au mot de passe.");
        }

    }

    // Getters
    public Skater getData() {
        return data;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
