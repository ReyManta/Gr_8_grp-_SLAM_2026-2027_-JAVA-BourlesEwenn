
package gsb.tests;

import gsb.modele.Medecin;
import gsb.service.MedecinService;

/**
 * Test de {@link gsb.service.MedecinService}.
 */
public class MedecinServiceTest {

	/**
	 * Recherche le médecin m002 et affiche toutes ses informations dans la console.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		Medecin unMedecin = MedecinService.rechercherMedecin("m002");
		System.out.println(unMedecin.getNom());
		System.out.println(unMedecin.getPrenom());
		System.out.println(unMedecin.getAdresse());
		System.out.println(unMedecin.getLaLocalite().getCodePostal());
		System.out.println(unMedecin.getLaLocalite().getVille());
		System.out.println(unMedecin.getTelephone());
		System.out.println(unMedecin.getPotentiel());
		System.out.println(unMedecin.getSpecialite());
		
		

	}

}
