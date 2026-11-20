package gsb.tests;

import gsb.modele.Localite;
import gsb.service.LocaliteService;

public class LocaliteServiceTest {

	public static void main(String[] args) {
		Localite uneLocalite = LocaliteService.rechercherLocalite("75000");
		if (uneLocalite != null) {
			System.out.println(uneLocalite.getCodePostal());
			System.out.println(uneLocalite.getVille());
		} else {
			System.out.println("Localite introuvable");
		}

		// Test du cas où le code est null : le service doit afficher son message d'erreur
		LocaliteService.rechercherLocalite(null);
	}

}