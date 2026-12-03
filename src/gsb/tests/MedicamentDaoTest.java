package gsb.tests;

import java.util.HashMap;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Test de {@link gsb.modele.dao.MedicamentDao}.
 */
public class MedicamentDaoTest {

	/**
	 * Charge le dictionnaire des médicaments et affiche le nom commercial du médicament 3MYC7.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		
		HashMap<String,Medicament> unDiccoMed = new HashMap<String,Medicament>();
		unDiccoMed =	MedicamentDao.retournerDictionnaireDesMedicament();
		if (unDiccoMed.containsKey("3MYC7")){
			System.out.println(unDiccoMed.get("3MYC7").getNomCommercial());
		}

	}

}

