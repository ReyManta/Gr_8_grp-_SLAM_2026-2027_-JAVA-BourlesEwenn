package gsb.vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

public class JIFMedicamentAjout extends JIFMedicament implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton ajouter;

	public JIFMedicamentAjout() {
		super();
		setTitle("Ajout d'un médicament");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		ajouter = new JButton("AJOUTER");
		pBoutons.add(ajouter);
		ajouter.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() != ajouter) {
			return;
		}

		String depot = JTdepot.getText().trim();
		String nom = JTnomCom.getText().trim();

		// le dépôt légal et le nom sont obligatoires
		if (depot.isEmpty() || nom.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Le dépôt légal et le nom commercial sont obligatoires.",
					"Ajout impossible", JOptionPane.WARNING_MESSAGE);
			return;
		}

		// on vérifie que le dépôt légal n'existe pas déjà
		if (MedicamentDao.rechercher(depot) != null) {
			JOptionPane.showMessageDialog(this, "Ce dépôt légal existe déjà.",
					"Ajout impossible", JOptionPane.WARNING_MESSAGE);
			return;
		}

		// le formulaire n'a pas de champ prix : on met 0
		Medicament unMedicament = new Medicament(depot, nom, JTcompo.getText(), JTeffets.getText(),
				JTcontreIndic.getText(), 0f, JTcodeFam.getText(), JTlibFam.getText());

		if (MedicamentDao.ajouter(unMedicament) == 1) {
			JOptionPane.showMessageDialog(this, "Médicament ajouté.");
			viderText();
		} else {
			JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout (voir la console).",
					"Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}