
package gsb.modele;

/**
 * Localité : un code postal et le nom de la ville qui lui correspond.
 *
 * Classe du modèle : elle ne contient que des données (attributs, constructeur,
 * accesseurs et modificateurs).
 */
public class Localite {
	/** Code postal de la localité (5 chiffres). */
	protected String codePostal;
	/** Nom de la ville. */
	protected String ville;
	/**
	 * Crée une localité.
	 *
	 * @param codePostal le code postal
	 * @param ville la ville
	 */
	public Localite(String codePostal, String ville) {
		this.codePostal = codePostal;
		this.ville = ville;
	}
	/**
	 * Renvoie le code postal.
	 *
	 * @return le code postal
	 */
	public String getCodePostal() {
		return codePostal;
	}
	/**
	 * Modifie le code postal.
	 *
	 * @param codePostal le code postal à enregistrer
	 */
	public void setCodePostal(String codePostal) {
		this.codePostal = codePostal;
	}
	/**
	 * Renvoie la ville.
	 *
	 * @return la ville
	 */
	public String getVille() {
		return ville;
	}
	/**
	 * Modifie la ville.
	 *
	 * @param ville la ville à enregistrer
	 */
	public void setVille(String ville) {
		this.ville = ville;
	}

}
