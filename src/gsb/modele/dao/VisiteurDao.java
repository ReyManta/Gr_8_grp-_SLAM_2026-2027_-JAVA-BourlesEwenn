package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import gsb.modele.Localite;
import gsb.modele.Visiteur;

/**
 * Accès à la table {@code VISITEUR} de la base de données (DAO = Data Access Object).
 */
public class VisiteurDao {

	/**
	 * Recherche un visiteur à partir de son matricule. La localité du visiteur est aussi chargée.
	 *
	 * @param matricule matricule du visiteur
	 * @return le visiteur trouvé, ou {@code null} s'il n'existe pas
	 */
	public static Visiteur rechercher(String matricule){
		Visiteur unVisiteur = null;
		Localite uneLocalite = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR where MATRICULE ='"+matricule+"'");
		try {
			if (reqSelection.next()) {
				uneLocalite = LocaliteDao.rechercher(reqSelection.getString(7));
				unVisiteur = new Visiteur(
						reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3), reqSelection.getString(4),
						reqSelection.getString(5), reqSelection.getString(6), uneLocalite, reqSelection.getString(8),
						reqSelection.getDate(9), reqSelection.getInt(10), reqSelection.getString(11), reqSelection.getString(12));
			}
		}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from VISITEUR where MATRICULE ='"+matricule+"'");
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}

	/**
	 * Retourne tous les visiteurs de la base de données.
	 *
	 * @return la liste des visiteurs
	 */
	public static ArrayList<Visiteur> retournerCollectionDesVisiteurs(){
		ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR");
		try{
			while (reqSelection.next()) {
				String matricule = reqSelection.getString(1);
				collectionDesVisiteurs.add(VisiteurDao.rechercher(matricule));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesVisiteurs()");
		}
		return collectionDesVisiteurs;
	}

	/**
	 * Retourne tous les visiteurs de la base de données sous forme de dictionnaire.
	 *
	 * @return un dictionnaire dont la clé est le matricule et la valeur le visiteur
	 */
	public static HashMap<String,Visiteur> retournerDictionnaireDesVisiteurs(){
		HashMap<String, Visiteur> diccoDesVisiteurs = new HashMap<String, Visiteur>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR");
		try{
			while (reqSelection.next()) {
				String matricule = reqSelection.getString(1);
				diccoDesVisiteurs.put(matricule, VisiteurDao.rechercher(matricule));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDictionnaireDesVisiteurs()");
		}
		return diccoDesVisiteurs;
	}

	/**
	 * Ajoute un visiteur dans la base de données.
	 *
	 * @param unVisiteur visiteur à ajouter
	 * @return 1 si l'ajout a réussi, 0 sinon
	 */
	public static int ajouter(Visiteur unVisiteur){
		String req = "insert into VISITEUR values ('"
				+ echapper(unVisiteur.getMatricule()) + "', '"
				+ echapper(unVisiteur.getNom()) + "', '"
				+ echapper(unVisiteur.getPrenom()) + "', '"
				+ echapper(unVisiteur.getLogin()) + "', '"
				+ echapper(unVisiteur.getMdp()) + "', '"
				+ echapper(unVisiteur.getAdresse()) + "', '"
				+ echapper(unVisiteur.getUneLocalite().getCodePostal()) + "', '"
				+ echapper(unVisiteur.getTelephone()) + "', '"
				+ unVisiteur.getDateEntree() + "', "
				+ unVisiteur.getPrime() + ", '"
				+ echapper(unVisiteur.getCodeUnite()) + "', '"
				+ echapper(unVisiteur.getNomUnite()) + "')";
		int resultat = ConnexionMySql.execReqMaj(req);
		ConnexionMySql.fermerConnexionBd();
		return resultat;
	}

	/**
	 * Prépare un texte pour une requête SQL : les apostrophes sont doublées.
	 *
	 * @param texte texte à préparer (peut être {@code null})
	 * @return le texte préparé, ou une chaîne vide si le texte est {@code null}
	 */
	private static String echapper(String texte){
		if (texte == null) return "";
		return texte.replace("'", "''");
	}

}
