
package gsb.vue;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gsb.modele.Medicament;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicament extends JInternalFrame  {
	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 1L;
	protected JPanel p;  
	protected JPanel pTexte;
	protected JPanel pBoutons;
	

	protected JLabel JLdepot;
	protected JLabel JLnomCom;
	protected JLabel JLcompo;
	protected JLabel JLeffets;
	protected JLabel JLcontreIndic;
    protected JLabel JLcodeFam;
    protected JLabel JLlibFam;
    ;
    
	protected JTextField JTdepot;
	protected JTextField JTnomCom;
	protected JTextField JTcompo;
	protected JTextField JTeffets;
	protected JTextField JTcontreIndic;
    protected JTextField JTcodeFam;
    protected JTextField JTlibFam;
	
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
