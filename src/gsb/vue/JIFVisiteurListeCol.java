
package gsb.vue;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Fenêtre qui affiche la liste des visiteurs dans un tableau (données lues dans une liste).
 * On tape le code d'un élément puis on clique sur le bouton pour ouvrir sa fiche.
 */
public class JIFVisiteurListeCol extends JInternalFrame implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	/** Liste des visiteurs, lue dans la base de données. */
	private ArrayList<Visiteur> lesVisiteurs;


	/** Panneau principal de la fenêtre. */
	protected JPanel p;
	/** Barre de défilement qui entoure le tableau. */
	protected JScrollPane scrollPane;
	/** Panneau qui contient la zone de saisie et le bouton. */
	protected JPanel pSaisie;
	/** Zone de saisie du code de l'élément dont on veut voir la fiche. */
	protected JTextField JTmatriculeVisiteur;
	/** Bouton qui ouvre la fiche de l'élément saisi. */
	protected JButton JBafficherFiche;
	/** Fenêtre principale, utilisée pour ouvrir la fiche. */
	protected MenuPrincipal fenetreContainer;

	/**
	 * Crée la fenêtre, lit les visiteurs dans la base et remplit le tableau.
	 *
	 * @param uneFenetreContainer fenêtre principale de l'application
	 */
	public JIFVisiteurListeCol(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des données Visiteur dans la collection
		lesVisiteurs = VisiteurDao.retournerCollectionDesVisiteurs();

		int nbLignes = lesVisiteurs.size();

		JTable table;
		
		

		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][3] ;
		for(Visiteur unVisiteur : lesVisiteurs){
			data[i][0] = unVisiteur.getMatricule();
			data[i][1] = unVisiteur.getNom();
			data[i][2] = unVisiteur.getPrenom();
			i++;
			}
		String[] columnNames = {"Matricule", "Nom","Prenom"};
		table = new JTable(data, columnNames);
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTmatriculeVisiteur = new JTextField(20);
		JTmatriculeVisiteur.setMaximumSize(JTmatriculeVisiteur.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche visiteur");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(JTmatriculeVisiteur);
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
   			Visiteur unVisiteur = VisiteurDao.rechercher(JTmatriculeVisiteur.getText());
   			if (unVisiteur!=null){
   	   			fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
   			}
   		}	
	}
}