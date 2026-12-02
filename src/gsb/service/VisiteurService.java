
package gsb.service;

import gsb.modele.Visiteur;
import gsb.modele.dao.LocaliteDao;
import gsb.modele.dao.VisiteurDao;
import gsb.utils.ValidationUtils;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class VisiteurService {
	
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
	 * Ajoute un visiteur apres verification des donnees.
	 * @return 1 si l'ajout a reussi, 0 sinon
	 * @throws Exception message d'erreur a afficher a l'utilisateur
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
