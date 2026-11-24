
package gsb.vue;



import gsb.modele.Medicament;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicamentFiche extends JIFMedicament {

	private static final long serialVersionUID = 1L;

	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		this.remplirText(unMedicament);

	}
	

}
