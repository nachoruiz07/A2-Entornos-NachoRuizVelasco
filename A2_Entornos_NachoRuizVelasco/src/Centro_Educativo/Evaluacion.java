package Centro_Educativo;

public class Evaluacion {
	 private Alumno alumno;
	 private double nota;
	 public Evaluacion(Alumno alumno, double nota) {
		super();
		this.alumno = alumno;
		this.nota = nota;
	 }
	 public Alumno getAlumno() {
		 return alumno;
	 }
	
	 public double getNota() {
		 return nota;
	 }
	 @Override
	 public String toString() {
		return "Evaluacion [alumno=" + alumno + ", nota=" + nota + "]";
	 }
	 
	 
	 
}
