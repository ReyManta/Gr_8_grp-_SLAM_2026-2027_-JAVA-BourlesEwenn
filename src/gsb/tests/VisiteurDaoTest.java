package gsb.tests;

import java.util.HashMap;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

public class VisiteurDaoTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		HashMap<String,Visiteur> unDiccoVisiteur = new HashMap<String,Visiteur>();
		unDiccoVisiteur = VisiteurDao.retournerDictionnaireDesVisiteurs();
		if (unDiccoVisiteur.containsKey("a131")){
			System.out.println(unDiccoVisiteur.get("a131").getNom());
		}

	}

}
