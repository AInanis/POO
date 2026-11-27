package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Barrio;
import modelo.Comuna;
import modelo.TrazadoFormal;
import modelo.UrbanizacionPlanificada;
import modelo.ComplejoHabitacional;
public class DAO_Barrio {

	
	public void agregarBarrio(Barrio barrio) {

		Connection c = null;
		   String sql = "INSERT INTO barrios(nombreBarrio, hectareas, tipoBarrio, cantidadPH, porcentajeAsfalto, numeroLey, aguaFormal, monoblocks, consorcioActivo, numeroComuna) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			c = DAO_conexion.conectar();
			PreparedStatement stmt = c.prepareStatement(sql);
               stmt.setString(1, barrio.getNombre());
		       stmt.setDouble(2, barrio.getSuperficieHectareas());
		
		        if (barrio instanceof TrazadoFormal) {

		       TrazadoFormal tf = (TrazadoFormal) barrio;
               stmt.setString(3, "Trazado formal");
		       stmt.setInt(4, tf.getCantidadEdificiosPH());
		       stmt.setDouble(5, tf.getPorcentajeAsfalto());
		       stmt.setNull(6, java.sql.Types.DOUBLE);
		       stmt.setNull(7, java.sql.Types.BOOLEAN);
		       stmt.setNull(8, java.sql.Types.INTEGER);
		       stmt.setNull(9, java.sql.Types.BOOLEAN);


		        } else if (barrio instanceof UrbanizacionPlanificada) {

		        UrbanizacionPlanificada up = (UrbanizacionPlanificada) barrio;
		        stmt.setString(3, "UrbanizaciPlanificada");
		        stmt.setNull(4,  java.sql.Types.DOUBLE);
	            stmt.setNull(5, java.sql.Types.DOUBLE);
                stmt.setInt(6, up.getNumeroLeyIntegracion());
		        stmt.setBoolean(7, up.isConexionFormalAgua());
		        stmt.setNull(8, java.sql.Types.INTEGER);
	            stmt.setNull(9, java.sql.Types.BOOLEAN);
		            
                } else if (barrio instanceof ComplejoHabitacional) {
		        ComplejoHabitacional ch = (ComplejoHabitacional) barrio;
		        stmt.setString(3, "Complejo Habitacional");
		        stmt.setNull(4,  java.sql.Types.DOUBLE);
		        stmt.setNull(5,  java.sql.Types.DOUBLE);
		        stmt.setNull(6,  java.sql.Types.INTEGER);
		        stmt.setNull(7, java.sql.Types.BOOLEAN);
		        stmt.setInt(8, ch.getCantidadMonoblocks());
		        stmt.setBoolean(9, ch.isConsorcioActivo());

		        }	
		        if (barrio.getComuna() != null) {
		            stmt.setInt(10, barrio.getComuna().getNumeroComuna());
		        } else {
		            stmt.setNull(10, java.sql.Types.INTEGER);
		        }
		        stmt.executeUpdate();
		        
		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			DAO_conexion.cerrar(c);

		}
	}
	
	
	public void eliminarPorParametro (Barrio barrio) {
		Connection c = null;
		String SQL = "DELETE from barrios WHERE nombreBarrio = ?";
		try {
			c = DAO_conexion.conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			 stmt.setString(1, barrio.getNombre());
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
	
	public ArrayList<Barrio> consultarBarrio() {
	    Connection c = null;
	    String sql = "SELECT * FROM barrios";
	    ArrayList<Barrio> solucion = new ArrayList<>();
	    
	    try {
	        c = DAO_conexion.conectar();
	        Statement stmt = c.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);
	        
	        while (rs.next()) {
	            String nombreBarrio = rs.getString("nombreBarrio");
	            double hectareas = rs.getDouble("hectareas");
	            String tipoBarrio = rs.getString("tipoBarrio");
	            int numComuna = rs.getInt("numeroComuna");
	            Comuna comunaObj = new Comuna(numComuna, "", 0);
	            Barrio b = null;
	            if (tipoBarrio != null) {
	                if (tipoBarrio.equals("Trazado formal")) {
	                    int ph = rs.getInt("cantidadPH");
	                    double asfalto = rs.getDouble("porcentajeAsfalto");
	                    b = new TrazadoFormal(nombreBarrio, hectareas, ph, asfalto, comunaObj);
	                    
	                } else if (tipoBarrio.equals("UrbanizaciPlanificada")) {
	                    int ley = rs.getInt("numeroLey");
	                    boolean agua = rs.getBoolean("aguaFormal");
	                    b = new UrbanizacionPlanificada(nombreBarrio, hectareas, ley, agua, comunaObj);
	                    
	                } else if (tipoBarrio.equals("Complejo Habitacional")) {
	                    int monoblocks = rs.getInt("monoblocks");
	                    boolean consorcio = rs.getBoolean("consorcioActivo");
	                    b = new ComplejoHabitacional(nombreBarrio, hectareas, monoblocks, consorcio, comunaObj);
	                }
	            }
	            
	            if (b != null) {
	                solucion.add(b);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DAO_conexion.cerrar(c);
	    }
	    return solucion;
	}
	
	
	public void actualizarBarrioPorParametro(Barrio barrioAntes, Barrio BarrioNuevo) {
//nombreBarrio, hectareas, tipoBarrio, cantidadPH, porcentajeAsfalto, numeroLey, aguaFormal, monoblocks, consocioActivo, comuna
	    String sql = "UPDATE barrios SET hectareas = ?, tipoBarrio = ?, numeroComuna = ? WHERE nombreBarrio = ?";
	    Connection c = null;
	    try {
            c = DAO_conexion.conectar();
            PreparedStatement stnt = c.prepareStatement(sql);
            stnt.setDouble(1, BarrioNuevo.getSuperficieHectareas());
            stnt.setString(2, barrioAntes.getNombre());
            stnt.setObject(3, BarrioNuevo.getComuna());;
            int filas = stnt.executeUpdate();
            if (filas > 0) {
	            System.out.println("c modifico exito");
	        } else {
	            System.out.println("No se encontró la comuna");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }finally {
	       DAO_conexion.cerrar(c);
	    }
	    
	}
	
}
