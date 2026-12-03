
package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * Fenêtre principale de l'application GSB.
 *
 * Elle contient la barre de menus (Médecins, Médicaments, Visites, Visiteur). Chaque
 * choix de menu ouvre une fenêtre interne dans le bureau.
 */
public class MenuPrincipal extends JFrame implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 2591453837113855452L;

	/** Fenêtre interne actuellement affichée (une seule à la fois). */
	protected JInternalFrame myJInternalFrame;
	/** Bureau qui contient les fenêtres internes. */
	protected JDesktopPane desktopPane;
	/** Barre de menus. */
	protected JMenuBar mbar;
	/** Menu « Medecins ». */
	protected JMenu mMedecins;
	/** Menu « Medicaments ». */
	protected JMenu mMedicaments;
	/** Menu « Visiteur ». */
	protected JMenu mVisiteurs;
	

	/** Menu « Visites ». */
	JMenu mVisites;

	/**
	 * Crée la fenêtre principale, la barre de menus et ses choix, puis affiche la fenêtre.
	 */
	public MenuPrincipal() {

		myJInternalFrame = new JInternalFrame(); // pour affichage d'une seule
													// JInternalFrame a la fois
		desktopPane = new JDesktopPane();
		desktopPane.setBackground(Color.gray);
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);

		setTitle("GSB");
		setSize(500, 400);

		// Ajout d'une barre de menus a la fenetre
		mbar = new JMenuBar();
		mMedecins = new JMenu("Medecins");
		JMenuItem mC1 = new JMenuItem("Consultation Medecin");
		mC1.addActionListener(this); // installation d'un ecouteur d'action
		mMedecins.add(mC1);
		JMenuItem mC2 = new JMenuItem("Liste Medecins");
		mC2.addActionListener(this);
		mMedecins.add(mC2);

		mMedicaments = new JMenu("Medicaments");
		JMenuItem mE1 = new JMenuItem("Consultation Medicament");
		mE1.addActionListener(this); // installation d'un ecouteur d'action
		mMedicaments.add(mE1);
		JMenuItem mE2 = new JMenuItem("Ajout Medicaments");
		mE2.addActionListener(this);
		mMedicaments.add(mE2);
		JMenuItem mE3 = new JMenuItem("Liste Medicaments");
		mE3.addActionListener(this);
		mMedicaments.add(mE3);
		JMenuItem mE4 = new JMenuItem("Medicaments par Famille");
		mE4.addActionListener(this);
		mMedicaments.add(mE4);
		

		mVisites = new JMenu("Visites");
		JMenuItem mA1 = new JMenuItem("Consultation Visite");
		mA1.addActionListener(this); // installation d'un ecouteur d'action
		mVisites.add(mA1);
		JMenuItem mA2 = new JMenuItem("Ajout Visite");
		mA2.addActionListener(this);
		mVisites.add(mA2);
		
		mVisiteurs = new JMenu("Visiteur");
		JMenuItem mF1 = new JMenuItem("Liste Visiteur");
		mF1.addActionListener(this); // installation d'un ecouteur d'action
		mVisiteurs.add(mF1);
		JMenuItem mF2 = new JMenuItem("Ajout Visiteur");
		mF2.addActionListener(this);
		mVisiteurs.add(mF2);
		JMenuItem mF3 = new JMenuItem("Fiche Visiteur");
		mF3.addActionListener(this);
		mVisiteurs.add(mF3);

		mbar.add(mMedecins);
		mbar.add(mMedicaments);
		mbar.add(mVisites);
		mbar.add(mVisiteurs);
		setJMenuBar(mbar);
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	/**
	 * Gère les choix de menu : ouvre la fenêtre qui correspond au choix de l'utilisateur.
	 *
	 * @param evt événement déclenché par le choix de menu
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		// TODO Raccord de methode auto-genere
		if (evt.getSource() instanceof JMenuItem) {
			String ChoixOption = evt.getActionCommand();

			if (ChoixOption.equals("Consultation Medecin")) {
				ouvrirFenetre(new JIFMedecinCons());

			} else if (ChoixOption.equals("Liste Medecins")) {
				ouvrirFenetre(new JIFMedecinListeDic(this));

			} else if (ChoixOption.equals("Consultation Medicament")) {
				ouvrirFenetre(new JIFMedicamentCons());

			} else if (ChoixOption.equals("Ajout Medicaments")) {
				ouvrirFenetre(new JIFMedicamentAjout());

			} else if (ChoixOption.equals("Liste Medicaments")) {
				ouvrirFenetre(new JIFMedicamentListeCol(this));
				
			} else if (ChoixOption.equals("Medicaments par Famille")) {
				ouvrirFenetre(new JIFMedicamentParFamille());

			} else if (ChoixOption.equals("Liste Visiteur")) {
				ouvrirFenetre(new JIFVisiteurListeCol(this));
				
			} else if (ChoixOption.equals("Ajout Visiteur")) {
				ouvrirFenetre(new JIFVisiteurAjout());
				
			} else if (ChoixOption.equals("Fiche Visiteur")) {
				ouvrirFenetre(new JIFVisiteurListeDic(this));
			}
		}


	}

	/**
	 * Affiche une fenêtre interne dans le bureau. La fenêtre affichée avant est fermée.
	 *
	 * @param uneFenetre fenêtre interne à afficher
	 */
	public void ouvrirFenetre(JInternalFrame uneFenetre) {
		myJInternalFrame.dispose(); // si une fenetre etait deja affichee, elle
									// est liberee
		myJInternalFrame = uneFenetre;
		myJInternalFrame.setVisible(true);
		myJInternalFrame.setResizable(true);
		myJInternalFrame.setMaximizable(true);
		myJInternalFrame.setClosable(true);
		myJInternalFrame.setSize(480, 470);
		desktopPane.add(myJInternalFrame);
	}

}
