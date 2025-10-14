/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package checkers;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;

/**
 *
 * @author Auriane Mignon
 * * @param <T> L'entity à utiliser
 */
public abstract class FormChecker<T> {

        protected final HashMap<String, String> errors;
        //todo : Pourquoi avoir mis final ici ? Il est voué a être modifier ?
        protected T objet;
        protected final HttpServletRequest req;

        public FormChecker(HttpServletRequest req, T objet) {
            this.req = req;
            this.objet = objet;
            this.errors = new HashMap<>();
        }

        public abstract boolean checkForm();

        public HashMap<String, String> getErrors() {
            return errors;
        }

        public T getFormData() {
            return objet;
        }
    }

