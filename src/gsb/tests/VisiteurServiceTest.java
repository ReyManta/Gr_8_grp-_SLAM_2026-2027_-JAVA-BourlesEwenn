package gsb.tests;

import gsb.modele.Visiteur;
import gsb.service.VisiteurService;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class VisiteurServiceTest {

	/**
	 * @param args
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