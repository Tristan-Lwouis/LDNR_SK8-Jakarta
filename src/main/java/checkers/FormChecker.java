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
        protected final T formData;
        protected final HttpServletRequest req;

        public FormChecker(HttpServletRequest req, T formData) {
            this.req = req;
            this.formData = formData;
            this.errors = new HashMap<>();
        }

        public abstract boolean checkForm();

        public HashMap<String, String> getErrors() {
            return errors;
        }

        public T getFormData() {
            return formData;
        }
    }
