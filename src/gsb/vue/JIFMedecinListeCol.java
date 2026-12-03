
package gsb.vue;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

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

/**
 * Fenêtre qui affiche la liste des médecins dans un tableau (données lues dans une liste).
 * On tape le code d'un élément puis on clique sur le bouton pour ouvrir sa fiche.
 */
public class JIFMedecinListeCol extends JInternalFrame implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	/** Liste des médecins, lue dans la base de données. */
	private ArrayList<Medecin> lesMedecins;


	/** Panneau principal de la fenêtre. */
	protected JPanel p;
	/** Barre de défilement qui entoure le tableau. */
	protected JScrollPane scrollPane;
	/** Panneau qui contient la zone de saisie et le bouton. */
	protected JPanel pSaisie;
	/** Zone de saisie du code de l'élément dont on veut voir la fiche. */
	protected JTextField JTcodeMedecin;
	/** Bouton qui ouvre la fiche de l'élément saisi. */
	protected JButton JBafficherFiche;
	/** Fenêtre principale, utilisée pour ouvrir la fiche. */
	protected MenuPrincipal fenetreContainer;

	/**
	 * Crée la fenêtre, lit les médecins dans la base et remplit le tableau.
	 *
	 * @param uneFenetreContainer fenêtre principale de l'application
	 */
	public JIFMedecinListeCol(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des données Medecin dans la collection
		lesMedecins = MedecinDao.retournerCollectionDesMedecins();

		int nbLignes = lesMedecins.size();

		JTable table;
		
		

		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][4] ;
		for(Medecin unMedecin : lesMedecins){
			data[i][0] = unMedecin.getCodeMed();
			data[i][1] = unMedecin.getNom();
			data[i][2] = unMedecin.getPrenom();
			data[i][3] = unMedecin.getLaLocalite().getVille() ;
			i++;
			}
		String[] columnNames = {"Code", "Nom","Prenom","Ville"};
		table = new JTable(data, columnNames);
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTcodeMedecin = new JTextField(20);
		JTcodeMedecin.setMaximumSize(JTcodeMedecin.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche medecin");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(JTcodeMedecin);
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
   			Medecin unMedecin = MedecinDao.rechercher(JTcodeMedecin.getText());
   			if (unMedecin!=null){
   	   			fenetreContainer.ouvrirFenetre(new JIFMedecinFiche(unMedecin));
   			}
   		}	
	}
}
