package gsb.tests;

import java.util.HashMap;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Test de {@link gsb.modele.dao.VisiteurDao}.
 */
public class VisiteurDaoTest {

	/**
	 * Charge le dictionnaire des visiteurs et affiche le nom du visiteur a131.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		
		HashMap<String,Visiteur> unDiccoVisiteur = new HashMap<String,Visiteur>();
		unDiccoVisiteur = VisiteurDao.retournerDictionnaireDesVisiteurs();
		if (unDiccoVisiteur.containsKey("a131")){
			System.out.println(unDiccoVisiteur.get("a131").getNom());
		}

	}

}
