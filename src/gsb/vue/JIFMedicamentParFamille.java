package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.TreeMap;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Fenêtre « Médicament par famille ».
 * <p>
 * L'utilisateur choisit une famille dans une liste déroulante et le tableau
 * affiche les médicaments qui appartiennent à cette famille (dépôt légal, nom
 * commercial, composition, effets et contre-indications).
 * </p>
 * <p>
 * Les données sont lues une seule fois dans la base à l'ouverture de la
 * fenêtre. Ensuite, le filtrage par famille se fait directement en mémoire.
 * </p>
 *
 * @see gsb.modele.Medicament
 * @see gsb.modele.dao.MedicamentDao
 */
public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

	/** Identifiant de version de la classe (sérialisation). */
	private static final long serialVersionUID = 1L;

	/** Tous les médicaments lus dans la base à l'ouverture de la fenêtre. */
	private ArrayList<Medicament> lesMedicaments;

	/**
	 * Codes des familles, dans le même ordre que les éléments de la liste
	 * déroulante. Permet de retrouver le code à partir de l'indice sélectionné.
	 */
	private ArrayList<String> codesFamilles;

	/** Panneau principal de la fenêtre. */
	protected JPanel p;

	/** Panneau du haut : contient le libellé « Famille » et la liste déroulante. */
	protected JPanel pHaut;

	/** Panneau du bas : contient le bouton FERMER. */
	protected JPanel pBas;

	/** Libellé affiché devant la liste déroulante. */
	protected JLabel JLfamille;

	/** Liste déroulante permettant de choisir la famille. */
	protected JComboBox<String> JCfamille;

	/** Tableau qui affiche les médicaments de la famille choisie. */
	protected JTable table;

	/** Modèle de données du tableau (colonnes et lignes). */
	protected DefaultTableModel modele;

	/** Barre de défilement qui entoure le tableau. */
	protected JScrollPane scrollPane;

	/** Bouton qui ferme la fenêtre. */
	protected JButton JBfermer;

	/**
	 * Construit la fenêtre : lit les médicaments dans la base, remplit la liste
	 * déroulante avec les familles trouvées, puis affiche les médicaments de la
	 * première famille.
	 */
	public JIFMedicamentParFamille() {
		setTitle("Médicament par famille");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		// on lit la base une seule fois
		lesMedicaments = MedicamentDao.retournerCollectionDesMedicaments();

		// liste des familles (code -> libellé), triée par code, sans doublon
		TreeMap<String, String> familles = new TreeMap<String, String>();
		for (Medicament unMedicament : lesMedicaments) {
			if (unMedicament != null && unMedicament.getCode() != null) {
				familles.put(unMedicament.getCode(), unMedicament.getLibelle());
			}
		}

		// remplissage de la liste déroulante
		codesFamilles = new ArrayList<String>();
		DefaultComboBoxModel<String> modeleCombo = new DefaultComboBoxModel<String>();
		for (String code : familles.keySet()) {
			codesFamilles.add(code);
			modeleCombo.addElement(code + " - " + familles.get(code));
		}

		JLfamille = new JLabel("Famille");
		JCfamille = new JComboBox<String>(modeleCombo);
		JCfamille.addActionListener(this);

		pHaut = new JPanel();
		pHaut.add(JLfamille);
		pHaut.add(JCfamille);

		// création du tableau
		String[] colonnes = { "Dépôt légal", "Nom commercial", "Composition", "Effets", "Contre indications" };
		modele = new DefaultTableModel(colonnes, 0) {
			private static final long serialVersionUID = 1L;

			/**
			 * Les cellules ne sont pas modifiables : le tableau est en lecture
			 * seule.
			 *
			 * @param row    numéro de la ligne
			 * @param column numéro de la colonne
			 * @return toujours {@code false}
			 */
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		table = new JTable(modele);
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(440, 250));

		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		pBas = new JPanel();
		pBas.add(JBfermer);

		// mise en forme de la fenêtre
		p = new JPanel(new BorderLayout());
		p.add(pHaut, BorderLayout.NORTH);
		p.add(scrollPane, BorderLayout.CENTER);
		p.add(pBas, BorderLayout.SOUTH);
		getContentPane().add(p);

		// affiche directement la première famille
		if (!codesFamilles.isEmpty()) {
			JCfamille.setSelectedIndex(0);
			remplirTableau(codesFamilles.get(0));
		}
	}

	/**
	 * Remplit le tableau avec les médicaments d'une famille. Le tableau est vidé
	 * avant, pour ne pas garder les lignes de la famille précédente.
	 *
	 * @param codeFamille code de la famille dont on veut afficher les médicaments
	 */
	private void remplirTableau(String codeFamille) {
		modele.setRowCount(0); // vide le tableau
		for (Medicament unMedicament : lesMedicaments) {
			if (unMedicament != null && codeFamille.equals(unMedicament.getCode())) {
				modele.addRow(new Object[] { unMedicament.getDepotLegal(), unMedicament.getNomCommercial(),
						unMedicament.getCompo(), unMedicament.getEffets(), unMedicament.getContreIndic() });
			}
		}
	}

	/**
	 * Gère les actions de l'utilisateur sur la fenêtre :
	 * <ul>
	 * <li>changement de famille dans la liste déroulante : le tableau est mis à
	 * jour avec les médicaments de la nouvelle famille ;</li>
	 * <li>clic sur FERMER : la fenêtre est fermée.</li>
	 * </ul>
	 *
	 * @param evt événement déclenché par la liste déroulante ou par le bouton
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		Object source = evt.getSource();
		if (source == JCfamille) {
			int indice = JCfamille.getSelectedIndex();
			if (indice >= 0) {
				remplirTableau(codesFamilles.get(indice));
			}
		} else if (source == JBfermer) {
			dispose();
		}
	}
}
