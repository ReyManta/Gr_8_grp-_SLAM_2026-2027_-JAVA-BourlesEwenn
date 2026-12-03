
package gsb.vue;



import gsb.modele.Medecin;

/**
 * Fenêtre qui affiche la fiche de un médecin (lecture seule, sans bouton).
 */
public class JIFMedecinFiche extends JIFMedecin {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	/**
	 * Crée la fiche et la remplit avec les informations de un médecin.
	 *
	 * @param unMedecin un médecin à afficher
	 */
	public JIFMedecinFiche(Medecin unMedecin) {
		super();
		this.remplirText(unMedecin);

	}
	

}
