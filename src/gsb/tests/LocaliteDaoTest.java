package gsb.tests;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

public class LocaliteDaoTest {

	public static void main(String[] args) {
		Localite uneLocalite = LocaliteDao.rechercher("75000");
		if (uneLocalite != null) {
			System.out.println(uneLocalite.getCodePostal());
			System.out.println(uneLocalite.getVille());
		} else {
			System.out.println("Localite introuvable");
		}
	}

}