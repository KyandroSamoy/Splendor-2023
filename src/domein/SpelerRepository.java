package domein;

import persistentie.SpelerMapper;

/**
 * 
 * De SpelerRepository klasse is verantwoordelijk voor het ophalen van een
 * Speler object uit de persistente datastore met behulp van een gebruikersnaam
 * en geboortejaar combinatie.
 * 
 * @author Arthur
 */
public class SpelerRepository {
	private final SpelerMapper mapper;

	/**
	 * Maakt een nieuwe instantie van SpelerRepository en initialiseert het met een
	 * nieuwe instantie van SpelerMapper.
	 */
	public SpelerRepository() {
		mapper = new SpelerMapper();
	}

	/**
	 * Retrieves a Speler object from the persistent data store with the specified
	 * combination of username and birth year.
	 * 
	 * @param gebruikersnaam the username of the Speler to be retrieved.
	 * @param geboortejaar   the birth year of the Speler to be retrieved.
	 * @return the Speler object with the specified combination of username and
	 *         birth year.
	 * @throws NullPointerException if the Speler object cannot be found in the data
	 *                              store with the specified combination of username
	 *                              and birth year.
	 */
	public Speler geefSpeler(String gebruikersnaam, int geboortejaar) {
		Speler s = mapper.geefSpeler(gebruikersnaam, geboortejaar);
		if (s == null)
			throw new NullPointerException(
					"Speler bestaat niet in deze databank met de combinatie van gebruikersnaam en geboortejaar.");
		if (s.getGeboortejaar() == geboortejaar)
			return s;

		return null;
	}

}
