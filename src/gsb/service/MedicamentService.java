package gsb.service;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Couche service pour les médicaments : vérifie les données avant d'appeler le DAO.
 */
public class MedicamentService {
	/**
	 * Recherche un médicament à partir de son dépôt légal.
	 *
	 * Si le code est {@code null}, un message d'erreur est affiché dans la console.
	 *
	 * @param unCodeMedicament dépôt légal du médicament
	 * @return le médicament trouvé, ou {@code null}
	 */
	public static Medicament rechercherMedicament(String unCodeMedicament){
		Medicament unMedicament = null;
		try{
		if (unCodeMedicament==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unMedicament = MedicamentDao.rechercher(unCodeMedicament);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unMedicament;
	}
}
