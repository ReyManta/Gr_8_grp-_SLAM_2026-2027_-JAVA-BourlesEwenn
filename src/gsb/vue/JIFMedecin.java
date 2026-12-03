
package gsb.vue;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Medecin;

/**
 * Fenêtre interne de base pour afficher les informations d'un médecin.
 *
 * Elle contient les libellés et les zones de texte. Les fenêtres de consultation et
 * de fiche en héritent.
 */
public class JIFMedecin extends JInternalFrame  {
	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;
	/** Panneau principal de la fenêtre. */
	protected JPanel p;  
	/** Panneau qui contient les libellés et les zones de texte. */
	protected JPanel pTexte;
	/** Panneau qui contient les boutons. */
	protected JPanel pBoutons;
	

	/** Libellé du champ « code ». */
	protected JLabel JLcode;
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
    /** Libellé du champ « potentiel ». */
    protected JLabel JLpotentiel;
    /** Libellé du champ « spécialité ». */
    protected JLabel JLspecialite
    ;
    
	/** Zone de texte du champ « code ». */
	protected JTextField JTcode;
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
    /** Zone de texte du champ « potentiel ». */
    protected JTextField JTpotentiel;
    /** Zone de texte du champ « spécialité ». */
    protected JTextField JTspecialite;
	
    /**
     * Crée la fenêtre avec ses libellés et ses zones de texte vides.
     */
    public JIFMedecin() {
    	p = new JPanel();  // panneau principal de la fenetre
        pBoutons = new JPanel();    // panneau supportant les boutons
        pTexte = new JPanel(new GridLayout(9,2));
    	
    	 JLcode = new JLabel("Code");
         JLnom = new JLabel("Nom");
         JLprenom = new JLabel("Prénom");
         JLadresse = new JLabel("Adresse rue");
         JLcp = new JLabel("Code postal");
         JLville = new JLabel("Ville");
         JLtelephone = new JLabel("Téléphone");
         JLpotentiel = new JLabel("potentiel");
         JLspecialite = new JLabel("ASpecialite");
         
         JTcode = new JTextField(20);
         JTcode.setMaximumSize(JTcode.getPreferredSize());
         JTnom = new JTextField();
         JTprenom = new JTextField();
         JTadresse = new JTextField();    
         JTcp = new JTextField();
         JTville = new JTextField();
         JTtelephone = new JTextField();
         JTpotentiel = new JTextField();
         JTspecialite = new JTextField();
         
         pTexte.add(JLcode);
         pTexte.add(JTcode);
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
         pTexte.add(JLpotentiel);
         pTexte.add(JTpotentiel);
         pTexte.add(JLspecialite);
         pTexte.add(JTspecialite);
		
        // mise en forme de la fenetre

         p.add(pTexte);
         p.add(pBoutons);
         Container contentPane = getContentPane();
         contentPane.add(p);

	}
    
    /**
     * Remplit les zones de texte avec les informations d'un médecin.
     *
     * @param unMedecin médecin à afficher
     */
    public void remplirText(Medecin unMedecin) 	
    {  // methode qui permet de remplir les zones de texte a partir des valeurs passees en parametres
        JTcode.setText(unMedecin.getCodeMed());        
        JTnom.setText(unMedecin.getNom());
        JTprenom.setText(unMedecin.getPrenom());
        JTadresse.setText(unMedecin.getAdresse());    
        JTcp.setText(unMedecin.getLaLocalite().getCodePostal());
        JTville.setText(unMedecin.getLaLocalite().getVille());
        JTtelephone.setText(unMedecin.getTelephone());
        JTpotentiel.setText(unMedecin.getPotentiel());
        JTspecialite.setText(unMedecin.getSpecialite());
     }
     
      /**
       * Vide toutes les zones de texte.
       */
      public void viderText() 	
    {  // methode qui permet de vider les zones de texte 
        JTcode.setText("");        
        JTnom.setText("");
        JTprenom.setText("");
        JTadresse.setText("");    
        JTcp.setText("");
        JTville.setText("");
        JTtelephone.setText("");
        JTpotentiel.setText("");
        JTspecialite.setText("");
     }


    
}
