package Centro_Educativo;

import java.util.ArrayList;

public class Profesor extends Persona {
ArrayList<Asignatura> asignaturas;
	public Profesor(String nombre, String dni) {
		super(nombre, dni);
		// TODO Auto-generated constructor stub
		asignaturas = new ArrayList<>();
	}

	@Override
	public void mostrarInfo() {
		// TODO Auto-generated method stub
		System.out.println("Profesor: " +nombre+" DNI: "+dni);
		
	}
	
	public void impartirAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }

	public ArrayList<Asignatura> getAsignaturas() {
		return asignaturas;
	}
	

}
