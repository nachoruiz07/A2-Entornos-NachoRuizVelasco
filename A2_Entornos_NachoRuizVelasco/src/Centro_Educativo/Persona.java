package Centro_Educativo;

public abstract class Persona {
	 	protected String nombre;
	    protected String dni;

	    public Persona(String nombre, String dni) {
	        this.nombre = nombre;
	        this.dni = dni;
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    public String getDni() {
	        return dni;
	    }

	    public abstract void mostrarInfo();

	    @Override
	    public String toString() {
	        return nombre + " (DNI: " + dni + ")";
	    }

}
