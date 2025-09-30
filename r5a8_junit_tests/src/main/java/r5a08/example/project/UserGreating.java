package r5a08.example.project;

import java.util.regex.Pattern;

public class UserGreating {

    private static int MAX_LENGTH_OF_NAME=10;

    private static void checkNameIsEmpty(String nom)
            throws UserGreatingFailureException {
        if (nom.isEmpty()) {
            throw new UserGreatingFailureException("Le nom ne doit pas être vide");
        }
    }

    private static void checkNameIsTooLong(String nom) {
        if (nom.length()>MAX_LENGTH_OF_NAME) {
            throw new UserGreatingFailureException("Le nom est trop long");
        }

    }

    private static void checkNameContainsSpecialCharacters(String nom) {
        if (!Pattern.matches("^[a-zA-Z]+$", nom)) {
            throw new UserGreatingFailureException("Le nom possède des caractères spéciaux");
        }
    }

    public static String formatGreating(String nom){

        checkNameIsEmpty(nom);
        checkNameIsTooLong(nom);
        checkNameContainsSpecialCharacters(nom);

        return "Bonjour, " + nom;

    }

}