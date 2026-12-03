package gsb.service;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

/**
 * Couche service pour les localités : vérifie les données avant d'appeler le DAO.
 */
public class LocaliteService {

	/**
	 * Recherche une localité à partir de son code postal.
	 *
	 * Si le code est {@code null}, un message d'erreur est affiché dans la console.
	 *
	 * @param unCodeLocalite code postal de la localité
	 * @return la localité trouvée, ou {@code null}
	 */
	public static Localite rechercherLocalite(String unCodeLocalite){
		Localite uneLocalite = null;
		try{
			if (unCodeLocalite == null) {
				throw new Exception("Donnee obligatoire : code postal");
			}
			uneLocalite = LocaliteDao.rechercher(unCodeLocalite);
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		return uneLocalite;
	}

}