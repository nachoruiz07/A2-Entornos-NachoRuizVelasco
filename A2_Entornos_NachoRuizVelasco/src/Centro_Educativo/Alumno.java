package Centro_Educativo;

import java.util.ArrayList;

public class Alumno extends Persona{
	private ArrayList<Asignatura> asignaturas;

	public Alumno(String nombre, String dni) {
		super(nombre, dni);
		// TODO Auto-generated constructor stub
		asignaturas = new ArrayList<>();
	}

	@Override
	public void mostrarInfo() {
		// TODO Auto-generated method stub
		 System.out.println("Alumno: " +nombre+" DNI: "+dni);
		
	}
	
	public void matricularAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }
	

}
