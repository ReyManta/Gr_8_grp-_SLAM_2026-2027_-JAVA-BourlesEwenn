
package gsb.vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Fenêtre de consultation des médicaments : on les parcourt un par un avec les boutons
 * Premier, Suivant, Précédent et Dernier.
 */
public class JIFMedicamentCons extends JIFMedicament  implements ActionListener {
	
	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;
	/** Bouton qui affiche le premier élément de la liste. */
	private JButton premier;
    /** Bouton qui affiche l'élément suivant. */
    private JButton suivant;
    /** Bouton qui affiche l'élément précédent. */
    private JButton precedent; 
    /** Bouton qui affiche le dernier élément de la liste. */
    private JButton dernier; 
    /** Liste de tous les médicaments, lue dans la base de données. */
    private ArrayList<Medicament> lesMedicament;
	/** Position (à partir de 0) de l'élément affiché dans la liste. */
	private int indiceEnCours;
        
    /**
     * Crée la fenêtre, lit les médicaments dans la base et affiche le premier.
     */
    public JIFMedicamentCons() {
        super();
        premier = new JButton("Premier");
        pBoutons.add(premier);
        suivant = new JButton("Suivant");
        pBoutons.add(suivant);
        precedent = new JButton("Precedent");
        pBoutons.add(precedent);
        dernier = new JButton("Dernier");
        pBoutons.add(dernier);
        // declaration des sources d'evenements
        premier.addActionListener(this);
        suivant.addActionListener(this);
        precedent.addActionListener(this);
        dernier.addActionListener(this);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Consultation données Médicaments");
        
        // recuperation des donnees Medecin dans la collection
        lesMedicament = MedicamentDao.retournerCollectionDesMedicaments();
        indiceEnCours = 0;
        
        if (lesMedicament.size()!=0){ // si collection non vide, affichage des donnees du premier Medecin
        	Medicament leMedicament = lesMedicament.get(0);
	    	remplirText(leMedicament);
	    	}
        
        // ajout d'un ecouteur d'evenement pour la fermeture de la fenetre
        addInternalFrameListener(new InternalFrameAdapter(){
            public void  internalFrameClosing(InternalFrameEvent e) {
                          //le code que tu veux executer a la fermeture de la JInternalFrame
            }
        });
    }
	
    /**
     * Gère les clics sur les boutons de navigation et affiche l'élément demandé.
     *
     * @param evt événement déclenché par le clic sur un bouton
     */
    public void actionPerformed(ActionEvent evt) { 
		Object source = evt.getSource();
   		if (source == premier){
				indiceEnCours = 0;
				Medicament leMedicament = lesMedicament.get(indiceEnCours);
		    	remplirText(leMedicament);				}
		 else if (source == dernier){
				indiceEnCours = lesMedicament.size() - 1;
				Medicament leMedicament = lesMedicament.get(indiceEnCours);
		    	remplirText(leMedicament);
				}
		 else if (source == precedent){
				if (indiceEnCours > 0) indiceEnCours = indiceEnCours - 1;
				Medicament leMedicament = lesMedicament.get(indiceEnCours);
		    	remplirText(leMedicament);				}
		 else if (source == suivant){
				if (indiceEnCours < (lesMedicament.size() - 1)) indiceEnCours = indiceEnCours + 1;
				Medicament leMedicament = lesMedicament.get(indiceEnCours);
		    	remplirText(leMedicament);		    	}
 } // fin actionPerformed

}
