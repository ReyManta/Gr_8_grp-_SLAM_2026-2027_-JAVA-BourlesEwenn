
package gsb.modele.dao;

import gsb.modele.Localite;

import java.sql.ResultSet;


/**
 * Accès à la table {@code LOCALITE} de la base de données (DAO = Data Access Object).
 */
public class LocaliteDao {
	
	/**
	 * Recherche une localité à partir de son code postal.
	 *
	 * @param codeLocalite code postal de la localité
	 * @return la localité trouvée, ou {@code null} si elle n'existe pas
	 */
	public static Localite rechercher(String codeLocalite){
		Localite uneLocalite=null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from LOCALITE where CODEPOSTAL='"+codeLocalite+"'");
		try {
			if (reqSelection.next()) {
				uneLocalite = new Localite(reqSelection.getString(1), reqSelection.getString(2));	
			};
			}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from LOCALITE where CODEPOSTAL='"+codeLocalite+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return uneLocalite;
	}

	/**
	 * Ajoute une localité dans la base de données. Les apostrophes sont doublées pour ne pas casser la requête SQL.
	 *
	 * @param uneLocalite localité à ajouter
	 * @return 1 si l'ajout a réussi, 0 sinon
	 */
	public static int ajouter(Localite uneLocalite){
		String req = "insert into LOCALITE values ('"
				+ uneLocalite.getCodePostal().replace("'", "''") + "', '"
				+ uneLocalite.getVille().replace("'", "''") + "')";
		int resultat = ConnexionMySql.execReqMaj(req);
		ConnexionMySql.fermerConnexionBd();
		return resultat;
	}

}
