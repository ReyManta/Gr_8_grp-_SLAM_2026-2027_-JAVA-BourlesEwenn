
package gsb.vue;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

/**
 * Fenêtre de consultation des médecins : on les parcourt un par un avec les boutons
 * Premier, Suivant, Précédent et Dernier.
 */
public class JIFMedecinCons extends JIFMedecin  implements ActionListener {
	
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
    /** Liste de tous les médecins, lue dans la base de données. */
    private ArrayList<Medecin> lesMedecins;
	/** Position (à partir de 0) de l'élément affiché dans la liste. */
	private int indiceEnCours;
        
    /**
     * Crée la fenêtre, lit les médecins dans la base et affiche le premier.
     */
    public JIFMedecinCons() {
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
        setTitle("Consultation données Medecin");
        
        // recuperation des donnees Medecin dans la collection
        lesMedecins = MedecinDao.retournerCollectionDesMedecins();
        indiceEnCours = 0;
        
        if (lesMedecins.size()!=0){ // si collection non vide, affichage des donnees du premier Medecin
        	Medecin leMedecin = lesMedecins.get(0);
	    	remplirText(leMedecin);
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
				Medecin leMedecin = lesMedecins.get(indiceEnCours);
		    	remplirText(leMedecin);				}
		 else if (source == dernier){
				indiceEnCours = lesMedecins.size() - 1;
				Medecin leMedecin = lesMedecins.get(indiceEnCours);
		    	remplirText(leMedecin);
				}
		 else if (source == precedent){
				if (indiceEnCours > 0) indiceEnCours = indiceEnCours - 1;
				Medecin leMedecin = lesMedecins.get(indiceEnCours);
		    	remplirText(leMedecin);				}
		 else if (source == suivant){
				if (indiceEnCours < (lesMedecins.size() - 1)) indiceEnCours = indiceEnCours + 1;
				Medecin leMedecin = lesMedecins.get(indiceEnCours);
		    	remplirText(leMedecin);		    	}
 } // fin actionPerformed

}
