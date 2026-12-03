package gsb.modele;

/**
 * Médicament vendu par le laboratoire.
 *
 * Classe du modèle : elle ne contient que des données. Un médicament porte aussi
 * le code et le libellé de la famille à laquelle il appartient.
 */
public class Medicament {
	/** Dépôt légal du médicament (identifiant unique). */
	protected String depotLegal ;
	/** Nom commercial du médicament. */
	protected String nomCommercial ;
	/** Composition du médicament. */
	protected String compo ;
	/** Effets du médicament. */
	protected String effets ;
	/** Contre-indications du médicament. */
	protected String contreIndic ;
	/** Prix d'un échantillon du médicament. */
	protected float prixEchantillon;
	/** Code de la famille du médicament. */
	protected String code ;
	/** Libellé de la famille du médicament. */
	protected String libelle ;
	
	
	/**
	 * Crée un médicament à partir de toutes ses informations.
	 *
	 * @param depotLegal le dépôt légal
	 * @param nomCommercial le nom commercial
	 * @param compo la composition
	 * @param effets les effets
	 * @param contreIndic les contre-indications
	 * @param prixEchantillon le prix de l'échantillon
	 * @param code le code de la famille
	 * @param libelle le libellé de la famille
	 */
	public Medicament(String depotLegal, String nomCommercial, String compo,
			String effets, String contreIndic, float prixEchantillon,
			String code, String libelle) {
		this.depotLegal = depotLegal;
		this.nomCommercial = nomCommercial;
		this.compo = compo;
		this.effets = effets;
		this.contreIndic = contreIndic;
		this.prixEchantillon = prixEchantillon;
		this.code = code;
		this.libelle = libelle;
	}


	/**
	 * Renvoie le dépôt légal.
	 *
	 * @return le dépôt légal
	 */
	public String getDepotLegal() {
		return depotLegal;
	}


	/**
	 * Modifie le dépôt légal.
	 *
	 * @param depotLegal le dépôt légal à enregistrer
	 */
	public void setDepotLegal(String depotLegal) {
		this.depotLegal = depotLegal;
	}


	/**
	 * Renvoie le nom commercial.
	 *
	 * @return le nom commercial
	 */
	public String getNomCommercial() {
		return nomCommercial;
	}


	/**
	 * Modifie le nom commercial.
	 *
	 * @param nomCommercial le nom commercial à enregistrer
	 */
	public void setNomCommercial(String nomCommercial) {
		this.nomCommercial = nomCommercial;
	}


	/**
	 * Renvoie la composition.
	 *
	 * @return la composition
	 */
	public String getCompo() {
		return compo;
	}


	/**
	 * Modifie la composition.
	 *
	 * @param compo la composition à enregistrer
	 */
	public void setCompo(String compo) {
		this.compo = compo;
	}


	/**
	 * Renvoie les effets.
	 *
	 * @return les effets
	 */
	public String getEffets() {
		return effets;
	}


	/**
	 * Modifie les effets.
	 *
	 * @param effets les effets à enregistrer
	 */
	public void setEffets(String effets) {
		this.effets = effets;
	}


	/**
	 * Renvoie les contre-indications.
	 *
	 * @return les contre-indications
	 */
	public String getContreIndic() {
		return contreIndic;
	}


	/**
	 * Modifie les contre-indications.
	 *
	 * @param contreIndic les contre-indications à enregistrer
	 */
	public void setContreIndic(String contreIndic) {
		this.contreIndic = contreIndic;
	}


	/**
	 * Renvoie le prix de l'échantillon.
	 *
	 * @return le prix de l'échantillon
	 */
	public float getPrixEchantillon() {
		return prixEchantillon;
	}


	/**
	 * Modifie le prix de l'échantillon.
	 *
	 * @param prixEchantillon le prix de l'échantillon à enregistrer
	 */
	public void setPrixEchantillon(float prixEchantillon) {
		this.prixEchantillon = prixEchantillon;
	}


	/**
	 * Renvoie le code de la famille.
	 *
	 * @return le code de la famille
	 */
	public String getCode() {
		return code;
	}


	/**
	 * Modifie le code de la famille.
	 *
	 * @param code le code de la famille à enregistrer
	 */
	public void setCode(String code) {
		this.code = code;
	}


	/**
	 * Renvoie le libellé de la famille.
	 *
	 * @return le libellé de la famille
	 */
	public String getLibelle() {
		return libelle;
	}


	/**
	 * Modifie le libellé de la famille.
	 *
	 * @param libelle le libellé de la famille à enregistrer
	 */
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	

}
