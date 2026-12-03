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
 * Fenêtre "Médicament par famille" : on choisit une famille dans une liste
 * déroulante et le tableau affiche les médicaments de cette famille.
 */
public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Medicament> lesMedicaments;
	private ArrayList<String> codesFamilles; // même ordre que la liste déroulante

	protected JPanel p;
	protected JPanel pHaut;
	protected JPanel pBas;
	protected JLabel JLfamille;
	protected JComboBox<String> JCfamille;
	protected JTable table;
	protected DefaultTableModel modele;
	protected JScrollPane scrollPane;
	protected JButton JBfermer;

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

		String[] colonnes = { "Dépôt légal", "Nom commercial", "Composition", "Effets", "Contre indications" };
		modele = new DefaultTableModel(colonnes, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // tableau en lecture seule
			}
		};
		table = new JTable(modele);
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(440, 250));

		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		pBas = new JPanel();
		pBas.add(JBfermer);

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

	private void remplirTableau(String codeFamille) {
		modele.setRowCount(0); // vide le tableau
		for (Medicament unMedicament : lesMedicaments) {
			if (unMedicament != null && codeFamille.equals(unMedicament.getCode())) {
				modele.addRow(new Object[] { unMedicament.getDepotLegal(), unMedicament.getNomCommercial(),
						unMedicament.getCompo(), unMedicament.getEffets(), unMedicament.getContreIndic() });
			}
		}
	}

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
