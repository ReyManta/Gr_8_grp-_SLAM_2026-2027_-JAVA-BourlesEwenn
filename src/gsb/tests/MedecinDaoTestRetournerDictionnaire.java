
package gsb.tests;

import java.util.HashMap;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

/**
 * Test de {@link gsb.modele.dao.MedecinDao#retournerDictionnaireDesMedecins()}.
 */
public class MedecinDaoTestRetournerDictionnaire {

	/**
	 * Charge le dictionnaire des médecins et affiche le nom du médecin m002.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		
		HashMap<String,Medecin> unDicco = new HashMap<String,Medecin>();
		unDicco =	MedecinDao.retournerDictionnaireDesMedecins();
		if (unDicco.containsKey("m002")){
			System.out.println(unDicco.get("m002").getNom());
		}

	}

}
