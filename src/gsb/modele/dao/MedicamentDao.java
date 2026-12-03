package gsb.modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import gsb.modele.Medicament;

/**
 * Accès à la table {@code MEDICAMENT} de la base de données (DAO = Data Access Object).
 */
public class MedicamentDao {

	/**
	 * Recherche un médicament à partir de son dépôt légal.
	 *
	 * @param codeMedicament dépôt légal du médicament
	 * @return le médicament trouvé, ou {@code null} s'il n'existe pas
	 */
	public static Medicament rechercher(String codeMedicament){
		Medicament unMedicament=null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL ='"+codeMedicament+"'");
		try {
			if (reqSelection.next()) {
				unMedicament = new Medicament(reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3), reqSelection.getString(4), reqSelection.getString(5), reqSelection.getFloat(6), reqSelection.getString(7), reqSelection.getString(8) );	
			};
			}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from MEDICAMENT where MED_DEPOTLEGAL ='"+codeMedicament+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}
	
	/**
	 * Retourne tous les médicaments de la base de données.
	 *
	 * @return la liste des médicaments
	 */
	public static ArrayList<Medicament> retournerCollectionDesMedicaments(){
		ArrayList<Medicament> collectionDesMedicament = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String codeMedicament = reqSelection.getString(1);
		    collectionDesMedicament.add(MedicamentDao.rechercher(codeMedicament));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournercollectionDesMedicament()");
		}
		return collectionDesMedicament;
	}
	
	/**
	 * Retourne tous les médicaments de la base de données sous forme de dictionnaire.
	 *
	 * @return un dictionnaire dont la clé est le dépôt légal et la valeur le médicament
	 */
	public static HashMap<String,Medicament> retournerDictionnaireDesMedicament(){
		HashMap<String, Medicament> diccoDesMedicament = new HashMap<String, Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String codeMedicament = reqSelection.getString(1);
		    diccoDesMedicament.put(codeMedicament, MedicamentDao.rechercher(codeMedicament));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerdiccoDesMedicaments()");
		}
		return diccoDesMedicament;
	}

	/**
	 * Ajoute un médicament dans la base de données.
	 *
	 * @param unMedicament médicament à ajouter
	 * @return 1 si l'ajout a réussi, 0 sinon
	 */
	public static int ajouter(Medicament unMedicament){
		String req = "insert into MEDICAMENT values ('"
				+ echapper(unMedicament.getDepotLegal()) + "', '"
				+ echapper(unMedicament.getNomCommercial()) + "', '"
				+ echapper(unMedicament.getCompo()) + "', '"
				+ echapper(unMedicament.getEffets()) + "', '"
				+ echapper(unMedicament.getContreIndic()) + "', "
				+ unMedicament.getPrixEchantillon() + ", '"
				+ echapper(unMedicament.getCode()) + "', '"
				+ echapper(unMedicament.getLibelle()) + "')";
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

