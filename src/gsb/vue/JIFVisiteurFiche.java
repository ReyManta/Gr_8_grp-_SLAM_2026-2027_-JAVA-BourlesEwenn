
package gsb.vue;



import gsb.modele.Visiteur;

/**
 * Fenêtre qui affiche la fiche de un visiteur (lecture seule, sans bouton).
 */
public class JIFVisiteurFiche extends JIFVisiteur {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	/**
	 * Crée la fiche et la remplit avec les informations de un visiteur.
	 *
	 * @param unVisiteur un visiteur à afficher
	 */
	public JIFVisiteurFiche(Visiteur unVisiteur) {
		super();
		this.remplirText(unVisiteur);

	}
	

}