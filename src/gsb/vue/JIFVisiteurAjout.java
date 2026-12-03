package gsb.vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

import gsb.modele.Localite;
import gsb.modele.Visiteur;
import gsb.service.VisiteurService;
import gsb.utils.ValidationUtils;

/**
 * Fenêtre d'ajout d'un visiteur.
 *
 * La saisie de la date et de la prime est vérifiée ici ; les autres vérifications
 * (mot de passe, code postal, téléphone, matricule) sont faites par {@link gsb.service.VisiteurService}.
 */
public class JIFVisiteurAjout extends JIFVisiteur implements ActionListener {

	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;
	/** Bouton qui enregistre le visiteur. */
	private JButton ajouter;
	/** Libellé du champ « Login ». */
	private JLabel JLlogin;
	/** Libellé du champ « Mot de passe ». */
	private JLabel JLmdp;
	/** Zone de texte du login. */
	private javax.swing.JTextField JTlogin;
	/** Zone du mot de passe (les caractères saisis sont masqués). */
	private JPasswordField JPmdp;

	/**
	 * Crée la fenêtre d'ajout : ajoute les champs login et mot de passe au formulaire
	 * ainsi que le bouton AJOUTER.
	 */
	public JIFVisiteurAjout() {
		super();
		setTitle("Ajout d'un visiteur");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		// login et mot de passe : placés après le prénom (positions 6 à 9 de la grille)
		JLlogin = new JLabel("Login");
		JTlogin = new javax.swing.JTextField();
		JLmdp = new JLabel("Mot de passe");
		JPmdp = new JPasswordField(); // les caractères saisis sont masqués
		pTexte.add(JLlogin, 6);
		pTexte.add(JTlogin, 7);
		pTexte.add(JLmdp, 8);
		pTexte.add(JPmdp, 9);

		ajouter = new JButton("AJOUTER");
		pBoutons.add(ajouter);
		ajouter.addActionListener(this);
	}

	/**
	 * Vide toutes les zones de texte, y compris le login et le mot de passe.
	 */
	@Override
	public void viderText() {
		super.viderText();
		JTlogin.setText("");
		JPmdp.setText("");
	}

	/**
	 * Gère le clic sur AJOUTER : lit les champs, vérifie la date et la prime, puis demande
	 * au service d'ajouter le visiteur. Un message indique le résultat.
	 *
	 * @param evt événement déclenché par le bouton
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() != ajouter) {
			return;
		}

		// lecture des champs
		String matricule = JTmatricule.getText().trim();
		String nom = JTnom.getText().trim();
		String prenom = JTprenom.getText().trim();
		String login = JTlogin.getText().trim();
		String mdp = new String(JPmdp.getPassword());
		String adresse = JTadresse.getText().trim();
		String cp = JTcp.getText().trim();
		String ville = JTville.getText().trim();
		String telephone = JTtelephone.getText().trim();
		String dateTexte = JTdateEntree.getText().trim();
		String primeTexte = JTprime.getText().trim();
		String codeUnite = JTcodeUnite.getText().trim();
		String nomUnite = JTnomUnite.getText().trim();

		// vérifications qui concernent la saisie (date et prime)
		java.sql.Date dateEntree;
		if (!ValidationUtils.isDateValide(dateTexte)) {
			erreur("La date d'entrée doit être au format jj/mm/aaaa.");
			return;
		}
		try {
			dateEntree = new java.sql.Date(new SimpleDateFormat("dd/MM/yyyy").parse(dateTexte).getTime());
		} catch (Exception e) {
			erreur("La date d'entrée doit être au format jj/mm/aaaa.");
			return;
		}

		int prime;
		try {
			prime = primeTexte.isEmpty() ? 0 : Integer.parseInt(primeTexte);
		} catch (NumberFormatException e) {
			erreur("La prime doit être un nombre entier.");
			return;
		}

		Visiteur unVisiteur = new Visiteur(matricule, nom, prenom, login, mdp, adresse,
				new Localite(cp, ville), telephone, dateEntree, prime, codeUnite, nomUnite);

		// les autres vérifications sont faites dans le service
		try {
			if (VisiteurService.ajouterVisiteur(unVisiteur) == 1) {
				JOptionPane.showMessageDialog(this, "Visiteur ajouté.");
				viderText();
			} else {
				erreur("Erreur lors de l'ajout (voir la console).");
			}
		} catch (Exception e) {
			erreur(e.getMessage());
		}
	}

	/**
	 * Affiche un message d'avertissement.
	 *
	 * @param message texte du message à afficher
	 */
	private void erreur(String message) {
		JOptionPane.showMessageDialog(this, message, "Ajout impossible", JOptionPane.WARNING_MESSAGE);
	}
}
