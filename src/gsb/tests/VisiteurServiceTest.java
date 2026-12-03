package gsb.tests;

import gsb.modele.Visiteur;
import gsb.service.VisiteurService;

/**
 * Test de {@link gsb.service.VisiteurService}.
 */
public class VisiteurServiceTest {

	/**
	 * Recherche le visiteur a131 et affiche toutes ses informations dans la console.
	 *
	 * @param args arguments de la ligne de commande (non utilisés)
	 */
	public static void main(String[] args) {
		Visiteur unVisiteur = VisiteurService.rechercherVisiteur("a131");
		System.out.println(unVisiteur.getMatricule());
		System.out.println(unVisiteur.getNom());
		System.out.println(unVisiteur.getPrenom());
		System.out.println(unVisiteur.getLogin());
		System.out.println(unVisiteur.getMdp());
		System.out.println(unVisiteur.getAdresse());
		System.out.println(unVisiteur.getUneLocalite().getCodePostal());
		System.out.println(unVisiteur.getUneLocalite().getVille());
		System.out.println(unVisiteur.getTelephone());
		System.out.println(unVisiteur.getDateEntree());
		System.out.println(unVisiteur.getPrime());
		System.out.println(unVisiteur.getCodeUnite());
		System.out.println(unVisiteur.getNomUnite());
	}

}