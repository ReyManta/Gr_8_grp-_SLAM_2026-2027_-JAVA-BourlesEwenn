
package gsb.modele;

/**
 * Médecin que les visiteurs vont rencontrer.
 *
 * Classe du modèle : elle ne contient que des données. L'adresse du médecin est
 * complétée par un objet {@link Localite} (code postal et ville).
 */
public class Medecin {
	/** Code du médecin (identifiant unique). */
	protected String codeMed ;
	/** Nom du médecin. */
	protected String nom;
	/** Prénom du médecin. */
	protected String prenom;
	/** Adresse du médecin (rue). */
	protected String adresse;
	/** Localité du médecin (code postal et ville). */
	protected Localite laLocalite;
	/** Numéro de téléphone du médecin. */
	protected String telephone;
	/** Potentiel du médecin. */
	protected String potentiel;
	/** Spécialité complémentaire du médecin. */
	protected String specialite;
	/**
	 * Crée un médecin à partir de toutes ses informations.
	 *
	 * @param codeMed le code du médecin
	 * @param nom le nom
	 * @param prenom le prénom
	 * @param adresse l'adresse (rue)
	 * @param laLocalite la localité
	 * @param telephone le numéro de téléphone
	 * @param potentiel le potentiel
	 * @param specialite la spécialité
	 */
	public Medecin(String codeMed, String nom, String prenom,
			String adresse, Localite laLocalite, String telephone,
			String potentiel, String specialite) {
		this.codeMed = codeMed;
		this.nom = nom;
		this.prenom = prenom;
		this.adresse = adresse;
		this.laLocalite = laLocalite;
		this.telephone = telephone;
		this.potentiel = potentiel;
		this.specialite = specialite;
	}
	/**
	 * Renvoie le code du médecin.
	 *
	 * @return le code du médecin
	 */
	public String getCodeMed() {
		return codeMed;
	}
	/**
	 * Modifie le code du médecin.
	 *
	 * @param codeMed le code du médecin à enregistrer
	 */
	public void setCodeMed(String codeMed) {
		this.codeMed = codeMed;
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
	public Localite getLaLocalite() {
		return laLocalite;
	}
	/**
	 * Modifie la localité.
	 *
	 * @param laLocalite la localité à enregistrer
	 */
	public void setLaLocalite(Localite laLocalite) {
		this.laLocalite = laLocalite;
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
	 * Renvoie le potentiel.
	 *
	 * @return le potentiel
	 */
	public String getPotentiel() {
		return potentiel;
	}
	/**
	 * Modifie le potentiel.
	 *
	 * @param potentiel le potentiel à enregistrer
	 */
	public void setPotentiel(String potentiel) {
		this.potentiel = potentiel;
	}
	/**
	 * Renvoie la spécialité.
	 *
	 * @return la spécialité
	 */
	public String getSpecialite() {
		return specialite;
	}
	/**
	 * Modifie la spécialité.
	 *
	 * @param specialite la spécialité à enregistrer
	 */
	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}
	
	
	

}
