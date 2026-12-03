package gsb.tests;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

/**
 * Test de {@link gsb.modele.dao.LocaliteDao}.
 */
public class LocaliteDaoTest {

	/**
	 * Recherche la localité 75000 et l'affiche dans la console.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		Localite uneLocalite = LocaliteDao.rechercher("75000");
		if (uneLocalite != null) {
			System.out.println(uneLocalite.getCodePostal());
			System.out.println(uneLocalite.getVille());
		} else {
			System.out.println("Localite introuvable");
		}
	}

}