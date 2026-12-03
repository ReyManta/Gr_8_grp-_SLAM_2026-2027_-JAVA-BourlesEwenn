
package gsb.service;

import gsb.modele.Visiteur;
import gsb.modele.dao.LocaliteDao;
import gsb.modele.dao.VisiteurDao;
import gsb.utils.ValidationUtils;

/**
 * Couche service pour les visiteurs : vérifie les données avant d'appeler le DAO.
 */
public class VisiteurService {
	
	/**
	 * Recherche un visiteur à partir de son matricule.
	 *
	 * Si le matricule est {@code null}, un message d'erreur est affiché dans la console.
	 *
	 * @param unMatriculeVisiteur matricule du visiteur
	 * @return le visiteur trouvé, ou {@code null}
	 */
	public static Visiteur rechercherVisiteur(String unMatriculeVisiteur){
		Visiteur unVisiteur = null;
		try{
		if (unMatriculeVisiteur==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		unVisiteur = VisiteurDao.rechercher(unMatriculeVisiteur);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unVisiteur;
	}

	/**
	 * Ajoute un visiteur après avoir vérifié ses données.
	 *
	 * Vérifications faites : champs obligatoires, mot de passe d'au moins 8 caractères,
	 * code postal (5 chiffres), numéro de téléphone, matricule pas encore utilisé.
	 * Si le code postal n'existe pas encore, la localité est créée (la ville est alors obligatoire).
	 *
	 * @param unVisiteur visiteur à ajouter
	 * @return 1 si l'ajout a réussi, 0 sinon
	 * @throws Exception message d'erreur à afficher à l'utilisateur si une donnée est incorrecte
	 */
	public static int ajouterVisiteur(Visiteur unVisiteur) throws Exception {
		if (unVisiteur.getMatricule().isEmpty() || unVisiteur.getNom().isEmpty()
				|| unVisiteur.getPrenom().isEmpty() || unVisiteur.getLogin().isEmpty()) {
			throw new Exception("Le matricule, le nom, le prénom et le login sont obligatoires.");
		}
		if (unVisiteur.getMdp().length() < 8) {
			throw new Exception("Le mot de passe doit contenir au moins 8 caractères.");
		}
		if (!ValidationUtils.isCodePostalValide(unVisiteur.getUneLocalite().getCodePostal())) {
			throw new Exception("Code postal invalide (5 chiffres).");
		}
		if (!unVisiteur.getTelephone().isEmpty() && !ValidationUtils.isTelephoneValide(unVisiteur.getTelephone())) {
			throw new Exception("Numéro de téléphone invalide.");
		}
		if (VisiteurDao.rechercher(unVisiteur.getMatricule()) != null) {
			throw new Exception("Ce matricule existe déjà.");
		}
		// si la localite n'existe pas encore, on la cree
		if (LocaliteDao.rechercher(unVisiteur.getUneLocalite().getCodePostal()) == null) {
			if (unVisiteur.getUneLocalite().getVille().isEmpty()) {
				throw new Exception("Ville obligatoire pour un nouveau code postal.");
			}
			LocaliteDao.ajouter(unVisiteur.getUneLocalite());
		}
		return VisiteurDao.ajouter(unVisiteur);
	}

}
