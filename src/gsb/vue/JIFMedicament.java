
package gsb.vue;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Medicament;

/**
 * Fenêtre interne de base pour afficher les informations d'un médicament.
 *
 * Elle contient les libellés et les zones de texte. Les fenêtres de consultation,
 * d'ajout et de fiche en héritent et ajoutent leurs propres boutons.
 */
public class JIFMedicament extends JInternalFrame  {
	/** Identifiant de version pour la sérialisation. */
	private static final long serialVersionUID = 1L;
	/** Panneau principal de la fenêtre. */
	protected JPanel p;  
	/** Panneau qui contient les libellés et les zones de texte. */
	protected JPanel pTexte;
	/** Panneau qui contient les boutons. */
	protected JPanel pBoutons;
	

	/** Libellé du champ « dépôt légal ». */
	protected JLabel JLdepot;
	/** Libellé du champ « nom commercial ». */
	protected JLabel JLnomCom;
	/** Libellé du champ « composition ». */
	protected JLabel JLcompo;
	/** Libellé du champ « effets ». */
	protected JLabel JLeffets;
	/** Libellé du champ « contre-indications ». */
	protected JLabel JLcontreIndic;
    /** Libellé du champ « code famille ». */
    protected JLabel JLcodeFam;
    /** Libellé du champ « libellé famille ». */
    protected JLabel JLlibFam;
    ;
    
    /**Zones de textes.	*/
	protected JTextField JTdepot;
	protected JTextField JTnomCom;
	protected JTextField JTcompo;
	protected JTextField JTeffets;
	protected JTextField JTcontreIndic;
    protected JTextField JTcodeFam;
    protected JTextField JTlibFam;
	
    /**
     * Crée la fenêtre avec ses libellés et ses zones de texte vides.
     */
    public JIFMedicament() {
    	p = new JPanel();  // panneau principal de la fenetre
        pBoutons = new JPanel();    // panneau supportant les boutons
        pTexte = new JPanel(new GridLayout(7,2));
    	
         JLdepot = new JLabel("Dépôt Légal");
         JLnomCom = new JLabel("Nom commercial");
         JLcompo = new JLabel("Composition");
         JLeffets = new JLabel("Effets");
         JLcontreIndic = new JLabel("Contre indications");
         JLcodeFam = new JLabel("Code famille");
         JLlibFam = new JLabel("Libellé famille");
         
         //JTcode = new JTextField(20);
         //JTcode.setMaximumSize(JTcode.getPreferredSize());
         JTdepot = new JTextField(20);
         JTnomCom = new JTextField(20);
         JTcompo = new JTextField(20);    
         JTeffets = new JTextField(20);
         JTcontreIndic = new JTextField(20);
         JTcodeFam = new JTextField(20);
         JTlibFam = new JTextField(20);
         
         pTexte.add(JLdepot);
         pTexte.add(JTdepot);
         pTexte.add(JLnomCom);
         pTexte.add(JTnomCom);
         pTexte.add(JLcompo);
         pTexte.add(JTcompo);
         pTexte.add(JLeffets);
         pTexte.add(JTeffets);
         pTexte.add(JLcontreIndic);
         pTexte.add(JTcontreIndic);
         pTexte.add(JLcodeFam);
         pTexte.add(JTcodeFam);
         pTexte.add(JLlibFam);
         pTexte.add(JTlibFam);
		
        // mise en forme de la fenetre

         p.add(pTexte);
         p.add(pBoutons);
         Container contentPane = getContentPane();
         contentPane.add(p);

	}
    
    /**
     * Remplit les zones de texte avec les informations d'un médicament.
     *
     * @param unMedicament médicament à afficher
     */
    public void remplirText(Medicament unMedicament) 	
    {  // methode qui permet de remplir les zones de texte a partir des valeurs passees en parametres
        JTdepot.setText(unMedicament.getDepotLegal());        
        JTnomCom.setText(unMedicament.getNomCommercial());
        JTcompo.setText(unMedicament.getCompo());
        JTeffets.setText(unMedicament.getEffets());    
        JTcontreIndic.setText(unMedicament.getContreIndic());
        JTcodeFam.setText(unMedicament.getCode());
        JTlibFam.setText(unMedicament.getLibelle());
     }
     
      /**
       * Vide toutes les zones de texte.
       */
      public void viderText() 	
    {  // methode qui permet de vider les zones de texte 
        JTdepot.setText("");        
        JTnomCom.setText("");
        JTcompo.setText("");
        JTeffets.setText("");    
        JTcontreIndic.setText("");
        JTcodeFam.setText("");
        JTlibFam.setText("");
     }


    
}
