package Centro_Educativo;

import java.util.ArrayList;

public class Centro {

	 private String nombre;
	 private ArrayList<Aula> aulas;          
	 private ArrayList<Profesor> profesores; 

	 public Centro(String nombre) {
	        this.nombre = nombre;
	        aulas = new ArrayList<>();
	        profesores = new ArrayList<>();
	    }

	 public void agregarAula(Aula aula) {
	        aulas.add(aula);
	    }

	 public void agregarProfesor(Profesor profesor) {
	        profesores.add(profesor);
	    }

	 @Override
	 public String toString() {
	        return "Centro: " + nombre;
	    }
}
