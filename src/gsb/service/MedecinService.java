
package gsb.service;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

/**
 * Couche service pour les médecins : vérifie les données avant d'appeler le DAO.
 */
public class MedecinService {
	
	/**
	 * Recherche un médecin à partir de son code.
	 *
	 * Si le code est {@code null}, un message d'erreur est affiché dans la console.
	 *
	 * @param unCodeMedecin code du médecin
	 * @return le médecin trouvé, ou {@code null}
	 */
	public static Medecin rechercherMedecin(String unCodeMedecin){
		Medecin unMedecin = null;
		try{
		if (unCodeMedecin==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unMedecin = MedecinDao.rechercher(unCodeMedecin);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unMedecin;
	}
	
}
