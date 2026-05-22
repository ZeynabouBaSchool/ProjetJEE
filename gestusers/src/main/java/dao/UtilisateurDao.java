package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import beans.Utilisateur;

public class UtilisateurDao
{
	
	private static Connection getConnection() throws SQLException
	{
		try
		{
			Context initCtx  = new InitialContext();
			Context envCtx   = (Context) initCtx.lookup("java:comp/env");
			DataSource ds    = (DataSource) envCtx.lookup("jdbc/gestusers4DB");
			return ds.getConnection();
		}
		catch (NamingException e)
		{
			throw new SQLException("Datasource JNDI introuvable : " + e.getMessage(), e);
		}
	}

	// ----------------------------------------------------------------
	// Ajouter un utilisateur
	// ----------------------------------------------------------------
	public static boolean ajouter(Utilisateur utilisateur)
	{
		String sql = "INSERT INTO utilisateurs (nom, prenom, login, password) VALUES (?, ?, ?, ?)";

		try (Connection conn = getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setString(1, utilisateur.getNom());
			ps.setString(2, utilisateur.getPrenom());
			ps.setString(3, utilisateur.getLogin());
			ps.setString(4, utilisateur.getPassword());
			ps.executeUpdate();
			return true;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	// ----------------------------------------------------------------
	// Lister tous les utilisateurs
	// ----------------------------------------------------------------
	public static ArrayList<Utilisateur> lister()
	{
		ArrayList<Utilisateur> liste = new ArrayList<>();
		String sql = "SELECT id, nom, prenom, login, password FROM utilisateurs ORDER BY id";

		try (Connection conn = getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql);
		     ResultSet rs = ps.executeQuery())
		{
			while (rs.next())
			{
				liste.add(new Utilisateur(
					rs.getInt("id"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("login"),
					rs.getString("password")
				));
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return liste;
	}

	// ----------------------------------------------------------------
	// Récupérer un utilisateur par son ID
	// ----------------------------------------------------------------
	public static Utilisateur get(int id)
	{
		String sql = "SELECT id, nom, prenom, login, password FROM utilisateurs WHERE id = ?";

		try (Connection conn = getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery())
			{
				if (rs.next())
				{
					return new Utilisateur(
						rs.getInt("id"),
						rs.getString("nom"),
						rs.getString("prenom"),
						rs.getString("login"),
						rs.getString("password")
					);
				}
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

		return null;
	}

	// ----------------------------------------------------------------
	// Modifier un utilisateur
	// ----------------------------------------------------------------
	public static boolean modifier(Utilisateur utilisateur)
	{
		String sql = "UPDATE utilisateurs SET nom=?, prenom=?, login=?, password=? WHERE id=?";

		try (Connection conn = getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setString(1, utilisateur.getNom());
			ps.setString(2, utilisateur.getPrenom());
			ps.setString(3, utilisateur.getLogin());
			ps.setString(4, utilisateur.getPassword());
			ps.setInt(5, utilisateur.getId());
			return ps.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}

	// ----------------------------------------------------------------
	// Supprimer un utilisateur
	// ----------------------------------------------------------------
	public static boolean supprimer(int id)
	{
		String sql = "DELETE FROM utilisateurs WHERE id = ?";

		try (Connection conn = getConnection();
		     PreparedStatement ps = conn.prepareStatement(sql))
		{
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			return false;
		}
	}
}
