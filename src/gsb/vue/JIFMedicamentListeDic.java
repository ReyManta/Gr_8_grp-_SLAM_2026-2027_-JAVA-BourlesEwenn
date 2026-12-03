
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

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Fenêtre qui affiche la liste des médicaments dans un tableau (données lues dans un dictionnaire).
 * On tape le code d'un élément puis on clique sur le bouton pour ouvrir sa fiche.
 */
public class JIFMedicamentListeDic extends JInternalFrame implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;

	//private ArrayList<Medicament> lesMedicaments;
	/** Dictionnaire des médicaments (clé = code, valeur = objet). */
	private HashMap<String,Medicament> diccoMedicament;


	/** Panneau principal de la fenêtre. */
	protected JPanel p;
	/** Barre de défilement qui entoure le tableau. */
	protected JScrollPane scrollPane;
	/** Panneau qui contient la zone de saisie et le bouton. */
	protected JPanel pSaisie;
	/** Zone de saisie du code de l'élément dont on veut voir la fiche. */
	protected JTextField JTcodeMedicament;
	/** Bouton qui ouvre la fiche de l'élément saisi. */
	protected JButton JBafficherFiche;
	/** Fenêtre principale, utilisée pour ouvrir la fiche. */
	protected MenuPrincipal fenetreContainer;
	/** Tableau qui affiche la liste. */
	protected JTable table;

	/**
	 * Crée la fenêtre, lit les médicaments dans la base et remplit le tableau.
	 *
	 * @param uneFenetreContainer fenêtre principale de l'application
	 */
	public JIFMedicamentListeDic(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des donnees Medicament dans la collection
		//lesMedicaments = MedicamentDao.retournerCollectionDesMedicaments();

		//int nbLignes = lesMedicaments.size();
		diccoMedicament = MedicamentDao.retournerDictionnaireDesMedicament();
		int nbLignes= diccoMedicament.size();
		
		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][3] ;
		//for(Medicament unMedicament : lesMedicaments){
		
		for (Map.Entry<String,Medicament> uneEntree : diccoMedicament.entrySet()){
			data[i][0] = uneEntree.getValue().getDepotLegal();
			data[i][1] = uneEntree.getValue().getNomCommercial();
			data[i][2] = uneEntree.getValue().getCode();
			i++;
			}
		String[] columnNames = {"Code", "Nom","Famille"};
		table = new JTable(data, columnNames);
		table.getSelectionModel().addListSelectionListener(table);
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTcodeMedicament = new JTextField(20);
		JTcodeMedicament.setMaximumSize(JTcodeMedicament.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche medecin");
		JBafficherFiche.addActionListener(this); // source d'evenement
		pSaisie.add(JTcodeMedicament);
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
   			if (diccoMedicament.containsKey(JTcodeMedicament.getText())){
   	   			Medicament unMedicament = diccoMedicament.get(JTcodeMedicament.getText());
   	   			fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(unMedicament));
   			}
   		}
   		if(source == table){
   			JTcodeMedicament.setText((String)table.getValueAt(table.getSelectedRow(), table.getSelectedColumn()));
   			
   		}
	}
}
