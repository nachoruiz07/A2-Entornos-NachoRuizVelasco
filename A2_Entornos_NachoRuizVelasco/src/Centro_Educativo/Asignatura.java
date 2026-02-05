package Centro_Educativo;

import java.util.ArrayList;

public class Asignatura implements Evaluable {

	private String nombre;
    private ArrayList<Evaluacion> evaluaciones;
    
	public Asignatura(String nombre) {
		super();
		this.nombre = nombre;
		evaluaciones = new ArrayList<>();
	}

	@Override
	public void evaluarAlumno(Alumno alumno, double nota) {
		// TODO Auto-generated method stub
		evaluaciones.add(new Evaluacion(alumno, nota));
		
	}

	public ArrayList<Evaluacion> getEvaluaciones() {
		return evaluaciones;
	}

	@Override
	public String toString() {
		return "Asignatura [nombre=" + nombre + ", evaluaciones=" + evaluaciones + "]";
	}

	
}
