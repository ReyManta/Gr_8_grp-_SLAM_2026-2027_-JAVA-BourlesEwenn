package gsb.vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class JIFVisiteurAjout extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton ajouter;

	public JIFVisiteurAjout() {
		super();
		setTitle("Ajout d'un visiteur");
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

		}
	}
