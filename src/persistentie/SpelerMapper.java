package persistentie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import domein.Speler;

public class SpelerMapper {
	public Speler geefSpeler(String gebruikersnaam, int geboortejaar) {
		Speler ik = null;
		try (Connection conn = DriverManager.getConnection(Connectie.JDBC_URL, Connectie.user, Connectie.password);
				PreparedStatement query = conn
						.prepareStatement("SELECT * FROM ID399273_g93.Spelers WHERE gebruikersnaam = ? AND geboortejaar = ?"))

		{
			query.setString(1, gebruikersnaam);
			query.setInt(2, geboortejaar);
			try (ResultSet rs = query.executeQuery()) {
				if (rs.next()) {
					ik = new Speler(gebruikersnaam, geboortejaar);
				}
			}
		}

		catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return ik;
	}
}
