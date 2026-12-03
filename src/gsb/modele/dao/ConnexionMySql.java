package gsb.modele.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Gère la connexion à la base de données MySQL et l'exécution des requêtes SQL.
 *
 * Toutes les méthodes sont statiques : il n'est pas nécessaire de créer un objet
 * {@code ConnexionMySql}. Les autres classes DAO s'en servent pour interroger la base.
 */
public class ConnexionMySql { // DAO = Data Access Object
	
	/** Connexion JDBC en cours (partagée par toutes les méthodes de la classe). */
	static Connection cnx;
	
	/**
	 * Crée un objet de connexion sans connexion ouverte (la connexion est mise à {@code null}).
	 */
	public ConnexionMySql(){
		cnx = null;
	}
	
	/**
	 * Ouvre la connexion à la base de données GSB avec JDBC.
	 *
	 * Si la connexion échoue, un message d'erreur est affiché dans la console.
	 */
	public static void connecterBd(){
		//connexion a la base de donnees a partir de jdbc
		String url = "jdbc:mysql://192.168.21.19:3306/GSB"; // url : chaine de connexion
		// try permet d'essayer de lancer la connexion
		try {Class.forName("com.mysql.cj.jdbc.Driver"); 
			cnx = DriverManager.getConnection(url,"admindb","password"); 
		} 
		// si la connexion echoue un message d'erreur est affiche
        catch(Exception e) {  System.out.println("Echec lors de la connexion");  } 

	}
	
	/**
	 * Exécute une requête de sélection (SELECT).
	 *
	 * La connexion reste ouverte tant que {@link #fermerConnexionBd()} n'est pas appelée.
	 *
	 * @param laRequete requête SQL de type SELECT
	 * @return le curseur contenant les lignes obtenues, ou {@code null} si la requête a échoué
	 */
	public static ResultSet execReqSelection(String laRequete){ 
		connecterBd();
		ResultSet resultatReq = null;
		try {
				Statement requete = cnx.createStatement(); 
				resultatReq =requete.executeQuery(laRequete); 
		} 
		catch(Exception e) {  System.out.println("Erreur requete : "+laRequete);  }
		return resultatReq;	
	}
	
	/**
	 * Exécute une requête de mise à jour (INSERT, UPDATE ou DELETE).
	 *
	 * @param laRequete requête SQL de type INSERT, UPDATE ou DELETE
	 * @return le nombre de lignes modifiées (1 pour un ajout réussi), 0 si la requête a échoué
	 */
	public static int execReqMaj(String laRequete){
		connecterBd();
		int nbMaj =0;
		try {
		Statement s = cnx.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
        nbMaj = s.executeUpdate(laRequete);
        s.close();}
		catch (Exception er) {
			er.printStackTrace(); 
			System.out.println("echec requete : "+laRequete); }
		return nbMaj;       
	}
	
	/**
	 * Ferme la connexion à la base de données.
	 *
	 * Tant que la connexion n'est pas fermée, les mises à jour ne sont pas définitives.
	 */
	public static void fermerConnexionBd(){
		try{cnx.close();}
		catch(Exception e) {  System.out.println("Erreur sur fermeture connexion");  } 
	}

}
