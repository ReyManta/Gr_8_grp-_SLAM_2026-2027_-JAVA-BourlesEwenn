package gsb.modele;

import java.sql.Date;

/**
 * Visiteur médical de l'entreprise GSB.
 *
 * Classe du modèle : elle ne contient que des données. L'adresse du visiteur est
 * complétée par un objet {@link Localite} (code postal et ville).
 */
public class Visiteur {
	/** Matricule du visiteur (identifiant unique). */
	protected String matricule ;
	/** Nom du visiteur. */
	protected String nom;
	/** Prénom du visiteur. */
	protected String prenom;
	/** Login de connexion du visiteur. */
	protected String login;
	/** Mot de passe du visiteur. */
	protected String mdp;
	/** Adresse du visiteur (rue). */
	protected String adresse;
	/** Localité du visiteur (code postal et ville). */
	protected Localite uneLocalite;
	/** Numéro de téléphone du visiteur. */
	protected String telephone;
	/** Date d'entrée du visiteur dans l'entreprise. */
	protected Date dateEntree;
	/** Prime du visiteur. */
	protected int prime;
	/** Code de l'unité de travail du visiteur. */
	protected String codeUnite;
	/** Nom de l'unité de travail du visiteur. */
	protected String nomUnite;
	
	
	/**
	 * Crée un visiteur à partir de toutes ses informations.
	 *
	 * @param matricule le matricule
	 * @param nom le nom
	 * @param prenom le prénom
	 * @param login le login
	 * @param mdp le mot de passe
	 * @param adresse l'adresse (rue)
	 * @param uneLocalite la localité
	 * @param telephone le numéro de téléphone
	 * @param dateEntree la date d'entrée
	 * @param prime la prime
	 * @param codeUnite le code de l'unité
	 * @param nomUnite le nom de l'unité
	 */
	public Visiteur(String matricule, String nom, String prenom, String login, String mdp,
			String adresse, Localite uneLocalite, String telephone, Date dateEntree, int prime, String codeUnite, String nomUnite) {
		this.matricule = matricule;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.mdp = mdp;
		this.adresse = adresse;
		this.uneLocalite = uneLocalite;
		this.telephone = telephone;
		this.dateEntree = dateEntree;
		this.prime = prime;
		this.codeUnite = codeUnite;
		this.nomUnite = nomUnite;
		
	}


	/**
	 * Renvoie le matricule.
	 *
	 * @return le matricule
	 */
	public String getMatricule() {
		return matricule;
	}


	/**
	 * Modifie le matricule.
	 *
	 * @param matricule le matricule à enregistrer
	 */
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}


	/**
	 * Renvoie le nom.
	 *
	 * @return le nom
	 */
	public String getNom() {
		return nom;
	}


	/**
	 * Modifie le nom.
	 *
	 * @param nom le nom à enregistrer
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}


	/**
	 * Renvoie le prénom.
	 *
	 * @return le prénom
	 */
	public String getPrenom() {
		return prenom;
	}


	/**
	 * Modifie le prénom.
	 *
	 * @param prenom le prénom à enregistrer
	 */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}


	/**
	 * Renvoie le login.
	 *
	 * @return le login
	 */
	public String getLogin() {
		return login;
	}


	/**
	 * Modifie le login.
	 *
	 * @param login le login à enregistrer
	 */
	public void setLogin(String login) {
		this.login = login;
	}


	/**
	 * Renvoie le mot de passe.
	 *
	 * @return le mot de passe
	 */
	public String getMdp() {
		return mdp;
	}


	/**
	 * Modifie le mot de passe.
	 *
	 * @param mdp le mot de passe à enregistrer
	 */
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}


	/**
	 * Renvoie l'adresse (rue).
	 *
	 * @return l'adresse (rue)
	 */
	public String getAdresse() {
		return adresse;
	}


	/**
	 * Modifie l'adresse (rue).
	 *
	 * @param adresse l'adresse (rue) à enregistrer
	 */
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}


	/**
	 * Renvoie la localité.
	 *
	 * @return la localité
	 */
	public Localite getUneLocalite() {
		return uneLocalite;
	}


	/**
	 * Modifie la localité.
	 *
	 * @param uneLocalite la localité à enregistrer
	 */
	public void setUneLocalite(Localite uneLocalite) {
		this.uneLocalite = uneLocalite;
	}


	/**
	 * Renvoie le numéro de téléphone.
	 *
	 * @return le numéro de téléphone
	 */
	public String getTelephone() {
		return telephone;
	}


	/**
	 * Modifie le numéro de téléphone.
	 *
	 * @param telephone le numéro de téléphone à enregistrer
	 */
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}


	/**
	 * Renvoie la date d'entrée.
	 *
	 * @return la date d'entrée
	 */
	public Date getDateEntree() {
		return dateEntree;
	}


	/**
	 * Modifie la date d'entrée.
	 *
	 * @param dateEntree la date d'entrée à enregistrer
	 */
	public void setDateEntree(Date dateEntree) {
		this.dateEntree = dateEntree;
	}


	/**
	 * Renvoie la prime.
	 *
	 * @return la prime
	 */
	public int getPrime() {
		return prime;
	}


	/**
	 * Modifie la prime.
	 *
	 * @param prime la prime à enregistrer
	 */
	public void setPrime(int prime) {
		this.prime = prime;
	}


	/**
	 * Renvoie le code de l'unité.
	 *
	 * @return le code de l'unité
	 */
	public String getCodeUnite() {
		return codeUnite;
	}


	/**
	 * Modifie le code de l'unité.
	 *
	 * @param codeUnite le code de l'unité à enregistrer
	 */
	public void setCodeUnite(String codeUnite) {
		this.codeUnite = codeUnite;
	}


	/**
	 * Renvoie le nom de l'unité.
	 *
	 * @return le nom de l'unité
	 */
	public String getNomUnite() {
		return nomUnite;
	}


	/**
	 * Modifie le nom de l'unité.
	 *
	 * @param nomUnite le nom de l'unité à enregistrer
	 */
	public void setNomUnite(String nomUnite) {
		this.nomUnite = nomUnite;
	}
}