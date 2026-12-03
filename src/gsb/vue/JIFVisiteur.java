
package gsb.vue;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Visiteur;

/**
 * Fenêtre interne de base pour afficher les informations d'un visiteur.
 *
 * Elle contient les libellés et les zones de texte. Les fenêtres d'ajout et de fiche
 * en héritent.
 */
public class JIFVisiteur extends JInternalFrame  {
	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;
	/** Panneau principal de la fenêtre. */
	protected JPanel p;  
	/** Panneau qui contient les libellés et les zones de texte. */
	protected JPanel pTexte;
	/** Panneau qui contient les boutons. */
	protected JPanel pBoutons;
	

	/** Libellé du champ « matricule ». */
	protected JLabel JLmatricule;
	/** Libellé du champ « nom ». */
	protected JLabel JLnom;
	/** Libellé du champ « prénom ». */
	protected JLabel JLprenom;
	/** Libellé du champ « adresse ». */
	protected JLabel JLadresse;
	/** Libellé du champ « code postal ». */
	protected JLabel JLcp;
    /** Libellé du champ « ville ». */
    protected JLabel JLville;
    /** Libellé du champ « téléphone ». */
    protected JLabel JLtelephone;
    /** Libellé du champ « date d'entrée ». */
    protected JLabel JLdateEntree;
    /** Libellé du champ « prime ». */
    protected JLabel JLprime;
    /** Libellé du champ « code unité ». */
    protected JLabel JLcodeUnite;
    /** Libellé du champ « nom unité ». */
    protected JLabel JLnomUnite;
    ;
    
	/** Zone de texte du champ « matricule ». */
	protected JTextField JTmatricule;
	/** Zone de texte du champ « nom ». */
	protected JTextField JTnom;
	/** Zone de texte du champ « prénom ». */
	protected JTextField JTprenom;
	/** Zone de texte du champ « adresse ». */
	protected JTextField JTadresse;
	/** Zone de texte du champ « code postal ». */
	protected JTextField JTcp;
    /** Zone de texte du champ « ville ». */
    protected JTextField JTville;
    /** Zone de texte du champ « téléphone ». */
    protected JTextField JTtelephone;
    /** Zone de texte du champ « date d'entrée ». */
    protected JTextField JTdateEntree;
    /** Zone de texte du champ « prime ». */
    protected JTextField JTprime;
    /** Zone de texte du champ « code unité ». */
    protected JTextField JTcodeUnite;
    /** Zone de texte du champ « nom unité ». */
    protected JTextField JTnomUnite;
	
    /**
     * Crée la fenêtre avec ses libellés et ses zones de texte vides.
     */
    public JIFVisiteur() {
    	p = new JPanel();  // panneau principal de la fenetre
        pBoutons = new JPanel();    // panneau supportant les boutons
        pTexte = new JPanel(new GridLayout(0,2));
    	
         JLmatricule = new JLabel("Code");
         JLnom = new JLabel("Nom");
         JLprenom = new JLabel("Prénom");
         JLadresse = new JLabel("Adresse rue");
         JLcp = new JLabel("Code postal");
         JLville = new JLabel("Ville");
         JLtelephone = new JLabel("Téléphone");
         JLdateEntree = new JLabel("Date entrée");
         JLprime = new JLabel("Prime");
         JLcodeUnite = new JLabel("Code Unité");
         JLnomUnite = new JLabel("Nom Unité");
         
         JTmatricule = new JTextField(20);
         JTmatricule.setMaximumSize(JTmatricule.getPreferredSize());
         JTnom = new JTextField();
         JTprenom = new JTextField();
         JTadresse = new JTextField();    
         JTcp = new JTextField();
         JTville = new JTextField();
         JTtelephone = new JTextField();
         JTdateEntree = new JTextField();
         JTprime = new JTextField();
         JTcodeUnite = new JTextField();
         JTnomUnite = new JTextField();
         
         pTexte.add(JLmatricule);
         pTexte.add(JTmatricule);
         pTexte.add(JLnom);
         pTexte.add(JTnom);
         pTexte.add(JLprenom);
         pTexte.add(JTprenom);
         pTexte.add(JLadresse);
         pTexte.add(JTadresse);
         pTexte.add(JLcp);
         pTexte.add(JTcp);
         pTexte.add(JLville);
         pTexte.add(JTville);
         pTexte.add(JLtelephone);
         pTexte.add(JTtelephone);
         pTexte.add(JLdateEntree);
         pTexte.add(JTdateEntree);
         pTexte.add(JLprime);
         pTexte.add(JTprime);
         pTexte.add(JLcodeUnite);
         pTexte.add(JTcodeUnite);
         pTexte.add(JLnomUnite);
         pTexte.add(JTnomUnite);
		
        // mise en forme de la fenetre

         p.add(pTexte);
         p.add(pBoutons);
         Container contentPane = getContentPane();
         contentPane.add(p);

	}
    
    /**
     * Remplit les zones de texte avec les informations d'un visiteur.
     *
     * Le code postal et la ville ne sont pas remplis par cette méthode.
     *
     * @param unVisiteur visiteur à afficher
     */
    public void remplirText(Visiteur unVisiteur) 	
    {  // methode qui permet de remplir les zones de texte a partir des valeurs passees en parametres
        JTmatricule.setText(unVisiteur.getMatricule());        
        JTnom.setText(unVisiteur.getNom());
        JTprenom.setText(unVisiteur.getPrenom());
        JTadresse.setText(unVisiteur.getAdresse());
        JTtelephone.setText(unVisiteur.getTelephone());
        JTdateEntree.setText(unVisiteur.getDateEntree() == null ? "" : unVisiteur.getDateEntree().toString());
        JTprime.setText(String.valueOf(unVisiteur.getPrime()));
        JTcodeUnite.setText(unVisiteur.getCodeUnite());
        JTnomUnite.setText(unVisiteur.getNomUnite());
     }
     
      /**
       * Vide toutes les zones de texte.
       */
      public void viderText() 	
    {  // methode qui permet de vider les zones de texte 
        JTmatricule.setText("");        
        JTnom.setText("");
        JTprenom.setText("");
        JTadresse.setText("");    
        JTcp.setText("");
        JTville.setText("");
        JTtelephone.setText("");
        JTdateEntree.setText("");
        JTprime.setText("");
        JTcodeUnite.setText("");
        JTnomUnite.setText("");
     }


    
}
