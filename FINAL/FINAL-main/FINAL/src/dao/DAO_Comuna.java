package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Comuna;
import modelo.Persona;

public class DAO_Comuna {
	public void agregarComuna(Comuna comuna) {

	    Connection c = null;

	    String sql = "INSERT INTO comuna(numeroComuna, sedeComunal, cantidadBarrio) VALUES (?, ?, ?)";

	    try {
	        c = DAO_conexion.conectar();

	        PreparedStatement stmt = c.prepareStatement(sql);

	        stmt.setInt(1, comuna.getNumeroComuna());
	        stmt.setString(2, comuna.getSedeComunal());
	        stmt.setInt(3, comuna.getCantidadBarrios());

	        int filas = stmt.executeUpdate();

	        if (filas > 0) {
	            System.out.println("Comuna guardada correctamente");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();

	    } finally {
	        DAO_conexion.cerrar(c);
	    }
	}
	
	
	public void eliminarPorParametro (Comuna comuna) {
		Connection c = null;
		String SQL = "DELETE from comuna WHERE numeroComuna = ?";
		try {
			c = DAO_conexion.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			 stmt.setInt(1, comuna.getNumeroComuna());
			 int filas = stmt.executeUpdate();
              if (filas > 0) {
		            System.out.println("shau registro");
		        } else {
		            System.out.println("No se encontrocomuna");
		        }

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			DAO_conexion.cerrar(c);

		}
	}
	
	
	public static ArrayList<Comuna> consultarComuna() {
		Connection c = null;
		String sql = "SELECT * from comuna";
		ArrayList<Comuna> solucion = new ArrayList<>();
		try {
			c = DAO_conexion.conectar();
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String sedeComunal = rs.getString("sedeComunal");
				int numeroComuna = rs.getInt("numeroComuna");
				int cantidadBarrios = rs.getInt("cantidadBarrio");
				Comuna p = new Comuna(numeroComuna,sedeComunal, cantidadBarrios);
				solucion.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DAO_conexion.cerrar(c);
		}
		return solucion;
	}
	
	public void actualizarComunaPorParametro(Comuna comunaAntes, Comuna comunaNueva) {

	    String sql = "UPDATE comuna SET sedeComunal = ? ,cantidadBarrio = ? WHERE numeroComuna = ?";
	    Connection c = null;
	    try {
           
            c = DAO_conexion.conectar();
            PreparedStatement stnt = c.prepareStatement(sql);
            stnt.setString(1, comunaNueva.getSedeComunal());
            stnt.setInt(2, comunaNueva.getCantidadBarrios());
            stnt.setInt(3, comunaAntes.getNumeroComuna());

	        int filas = stnt.executeUpdate();

	        if (filas > 0) {
	            System.out.println("c modifico exito");
	        } else {
	            System.out.println("no se encontro");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }finally {
	        DAO_conexion.cerrar(c);
	    }
	    
	}
}
