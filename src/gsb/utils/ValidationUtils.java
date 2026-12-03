
package gsb.utils;

import java.text.SimpleDateFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Méthodes pour vérifier le format des données saisies (e-mail, téléphone, code postal, date, entier).
 */
public class ValidationUtils {

    /**
     * Constructeur privé : la classe n'a que des méthodes statiques et n'est pas faite pour être instanciée.
     */
    private ValidationUtils() {

    }

    /**
     * Vérifie qu'une adresse e-mail est valide.
     *
     * @param email adresse e-mail à vérifier
     * @return {@code true} si l'adresse est valide, {@code false} sinon
     */
    public static boolean isEmailValide(String email) {
    	Pattern p = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,4}$");
    	Matcher m = p.matcher(email.toUpperCase());
    	return m.matches();
    }

    /**
     * Vérifie qu'un numéro de téléphone est valide.
     *
     * Formats acceptés : XXXXXXXXXX, XX XX XX XX XX, XX-XX-XX-XX-XX ou XX.XX.XX.XX.XX
     * (le numéro commence par 0 suivi d'un chiffre de 1 à 9).
     *
     * @param telephone numéro à vérifier
     * @return {@code true} si le numéro est valide, {@code false} sinon
     */
    public static boolean isTelephoneValide(String telephone) {
    	// num�ro de telephone sous la forme XXXXXXXXXX ou XX XX XX XX XX ou XX-XX-XX-XX-XX ou XX.XX.XX.XX.XX
    	Pattern p = Pattern.compile("^0[1-9]([-. ]?[0-9]{2}){4}$");
    	Matcher m = p.matcher(telephone.toUpperCase());
    	return m.matches();
    }
    
    /**
     * Vérifie qu'un code postal est valide (exactement 5 chiffres).
     *
     * @param codePostal code postal à vérifier
     * @return {@code true} si le code postal est valide, {@code false} sinon
     */
    public static boolean isCodePostalValide(String codePostal) {
    	Pattern p = Pattern.compile("^([0-9]{5})$");
    	Matcher m = p.matcher(codePostal.toUpperCase());
    	return m.matches();
    }
    
    /**
     * Vérifie qu'une date est valide au format jj/mm/aaaa.
     *
     * La date doit exister vraiment (par exemple, le 31/02/2026 est refusé).
     *
     * @param uneDate date à vérifier
     * @return {@code true} si la date est valide, {@code false} sinon
     */
    public static boolean isDateValide(String uneDate) {
    	boolean resultat = false;
    	 try {
    		 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    		 sdf.setLenient(false);
    		 sdf.parse(uneDate);
    		 resultat = true;
    		 } catch (Exception e) {
    			 resultat = false;
    		 }
    	return resultat;
    }
    
    /**
     * Vérifie qu'un texte représente un nombre entier.
     *
     * @param chaine texte à vérifier
     * @return {@code true} si le texte est un entier, {@code false} sinon
     */
    public boolean estUnEntier(String chaine) {
		try {
			Integer.parseInt(chaine);
		} catch (NumberFormatException e){
			return false;
		}
 
		return true;
	}
    
}
