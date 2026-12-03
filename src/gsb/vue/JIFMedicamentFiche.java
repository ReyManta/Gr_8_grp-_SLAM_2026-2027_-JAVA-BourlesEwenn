
package gsb.vue;



import gsb.modele.Medicament;

/**
 * Fenêtre qui affiche la fiche de un médicament (lecture seule, sans bouton).
 */
public class JIFMedicamentFiche extends JIFMedicament {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	/**
	 * Crée la fiche et la remplit avec les informations de un médicament.
	 *
	 * @param unMedicament un médicament à afficher
	 */
	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		this.remplirText(unMedicament);

	}
	

}
