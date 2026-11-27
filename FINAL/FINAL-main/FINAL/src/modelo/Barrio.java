package modelo;

public abstract class Barrio {
	  private String nombreBarrio;
	    private double Hectarea;
	    protected Comuna comuna;
	    
    
	    public Barrio(String nombreBarrio, double Hectarea, Comuna comuna) {
	        this.nombreBarrio = nombreBarrio;
	        this.Hectarea = Hectarea;
	        this.comuna = comuna;
	       
	    }

	    public abstract double calcularDensidad(int cantidadPersonas);

	    public abstract boolean tieneCriticidadHabitacional();
	    
	 
	    public String getNombre() {
	        return nombreBarrio;
	    }

	    public void setNombre(String nombre) {
	        this.nombreBarrio = nombre;
	    }

	    public double getSuperficieHectareas() {
	        return Hectarea;
	    }

	    public void setSuperficieHectareas(double superficieHectareas) {
	        this.Hectarea = superficieHectareas;
	    }

		public Comuna getComuna() {
			return comuna;
		}

		public void setComuna(Comuna comuna) {
			this.comuna = comuna;
		}

	  
}
