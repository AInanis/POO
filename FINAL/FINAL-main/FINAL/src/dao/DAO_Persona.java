package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;

import enums.SituacionLaboral;
import modelo.Barrio;
import modelo.Comuna;
import modelo.Persona;

public class DAO_Persona {
	public void agregarPersona(Persona p) {
		Connection c = null;
		String sql = "INSERT INTO persona(dni, nombre, apellido, fechaNacimiento, situacionLaboral, nombreBarrio) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try {
			c = DAO_conexion.conectar();
			PreparedStatement stmt = c.prepareStatement(sql);
			stmt.setString(1, p.getDni());
			stmt.setString(2, p.getNombre());
			stmt.setString(3, p.getApellido());
			stmt.setDate(4, Date.valueOf(p.getFechaNacimiento()));
			stmt.setString(5, p.getSituacionLaboral().name());
			if (p.getBarrio() != null) {
				stmt.setString(6, p.getBarrio().getNombre());
			} else {
				stmt.setNull(6, Types.VARCHAR);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DAO_conexion.cerrar(c);
		}
	}
	public void eliminarPersona(Persona p) {
		Connection c = null;
		String sql = "DELETE FROM persona WHERE dni = ?";
		try {
			c = DAO_conexion.conectar();
			PreparedStatement stmt = c.prepareStatement(sql);
			stmt.setString(1, p.getDni());
			 int filas = stmt.executeUpdate();
             if (filas > 0) {
		            System.out.println("shau registro");
		        } else {
		            System.out.println("No se encontroPersona");
		        }

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DAO_conexion.cerrar(c);
		}
	}
	
	public ArrayList<Persona> consultarPersona() {
		Connection c = null;
		String sql = "SELECT * from persona";
		ArrayList<Persona> solucion = new ArrayList<>();
		try {
			c = DAO_conexion.conectar();
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String DNI = rs.getString("DNI");
			    String nombre = rs.getString("nombre");
				String apellido = rs.getString("apellido");
				LocalDate fechaNacimiento = rs.getDate("fechaNacimiento").toLocalDate();
				SituacionLaboral st = SituacionLaboral.valueOf(rs.getString("situacionLaboral"));
				Barrio nombreBarrio = (Barrio) rs.getObject("nombreBarrio");
				Persona p = new Persona(DNI,nombre,apellido,fechaNacimiento,st,nombreBarrio);
				solucion.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DAO_conexion.cerrar(c);
		}
		return solucion;
	}
	
	public void actualizarPersona(Persona personaAnterior, Persona personaNueva) {

	    String sql = "UPDATE persona SET dni = ?, nombre = ?, apellido = ?, fechaNacimiento = ?, situacionLaboral = ?, nombreBarrio = ? WHERE dni = ?";


	    try {
            Connection c = null;
            c = DAO_conexion.conectar();
            PreparedStatement stmt = c.prepareStatement(sql);
            stmt.setString(1, personaNueva.getDni()); //para saber deuqe persona hablamos
	        stmt.setString(2, personaNueva.getNombre());
	        stmt.setString(3, personaNueva.getApellido());
	        stmt.setDate(4, Date.valueOf(personaNueva.getFechaNacimiento()));
	        stmt.setString(5, personaNueva.getSituacionLaboral().name());
	        if (personaNueva.getBarrio() != null) {
				stmt.setString(6, personaNueva.getBarrio().getNombre());
			} else {
				stmt.setNull(6, Types.VARCHAR);
			}
	        stmt.executeUpdate();
	        stmt.setString(7, personaAnterior.getDni());
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	

}
