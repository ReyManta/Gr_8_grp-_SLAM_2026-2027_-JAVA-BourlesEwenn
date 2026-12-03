
package gsb.vue;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Fenêtre qui affiche la liste des visiteurs dans un tableau (données lues dans un dictionnaire).
 * On tape le code d'un élément puis on clique sur le bouton pour ouvrir sa fiche.
 */
public class JIFVisiteurListeDic extends JInternalFrame implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	//private ArrayList<Visiteur> lesVisiteurs;
	/** Dictionnaire des visiteurs (clé = code, valeur = objet). */
	private HashMap<String,Visiteur> diccoVisiteur;


	/** Panneau principal de la fenêtre. */
	protected JPanel p;
	/** Barre de défilement qui entoure le tableau. */
	protected JScrollPane scrollPane;
	/** Panneau qui contient la zone de saisie et le bouton. */
	protected JPanel pSaisie;
	/** Zone de saisie du code de l'élément dont on veut voir la fiche. */
	protected JTextField JTmatricule;
	/** Bouton qui ouvre la fiche de l'élément saisi. */
	protected JButton JBafficherFiche;
	/** Fenêtre principale, utilisée pour ouvrir la fiche. */
	protected MenuPrincipal fenetreContainer;
	/** Tableau qui affiche la liste. */
	protected JTable table;

	/**
	 * Crée la fenêtre, lit les visiteurs dans la base et remplit le tableau.
	 *
	 * @param uneFenetreContainer fenêtre principale de l'application
	 */
	public JIFVisiteurListeDic(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des donnees Visiteur dans la collection
		//lesVisiteurs = VisiteurDao.retournerCollectionDesVisiteurs();

		//int nbLignes = lesVisiteurs.size();
		diccoVisiteur = VisiteurDao.retournerDictionnaireDesVisiteurs();
		int nbLignes= diccoVisiteur.size();
		
		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][3] ;
		//for(Visiteur unVisiteur : lesVisiteurs){
		
		for (Map.Entry<String,Visiteur> uneEntree : diccoVisiteur.entrySet()){
			data[i][0] = uneEntree.getValue().getMatricule();
			data[i][1] = uneEntree.getValue().getNom();
			data[i][2] = uneEntree.getValue().getPrenom();
			i++;
			}
		String[] columnNames = {"Code", "Nom","Prenom"};
		table = new JTable(data, columnNames);
		table.getSelectionModel().addListSelectionListener(table);
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTmatricule = new JTextField(20);
		JTmatricule.setMaximumSize(JTmatricule.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche medecin");
		JBafficherFiche.addActionListener(this); // source d'evenement
		pSaisie.add(JTmatricule);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);
		
		// mise en forme de la fenetre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Gère les actions de l'utilisateur : un clic sur le bouton ouvre la fiche
	 * de l'élément dont le code est saisi (rien ne se passe si le code n'existe pas).
	 *
	 * @param arg0 événement déclenché par le bouton
	 */
	@Override
	public void actionPerformed(ActionEvent arg0) {
		Object source = arg0.getSource();
   		if (source == JBafficherFiche){
   			if (diccoVisiteur.containsKey(JTmatricule.getText())){
   	   			Visiteur unVisiteur = diccoVisiteur.get(JTmatricule.getText());
   	   			fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
   			}
   		}
   		if(source == table){
   			JTmatricule.setText((String)table.getValueAt(table.getSelectedRow(), table.getSelectedColumn()));
   			
   		}
	}
}
