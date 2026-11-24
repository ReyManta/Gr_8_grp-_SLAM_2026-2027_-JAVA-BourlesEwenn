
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
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicamentCons extends JIFMedicament  implements ActionListener {
	
	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 1L;
	private JButton premier;
    private JButton suivant;
    private JButton precedent; 
    private JButton dernier; 
    private ArrayList<Medicament> lesMedicament;
	private int indiceEnCours;
        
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
