package Centro_Educativo;

public class Main {

	public static void main(String[] args) {
		//Instancia de las clases 
		
		Centro c = new Centro ("IES Antonio Gala");
		Aula a1 = new Aula (1, 35);
		Alumno al1 = new Alumno("Nacho", "11122233A");
        Profesor p1 = new Profesor("Pedro", "44455566B");
        Asignatura asig1 = new Asignatura("Entornos");
        ServicioDeInformes sdi = new ServicioDeInformes();
        
        //añado a los ArrayList
        
        c.agregarAula(a1);
        al1.matricularAsignatura(asig1);
        p1.impartirAsignatura(asig1);
        
        //pruebo el método
        sdi.generarInformeAlumno(al1);
        asig1.evaluarAlumno(al1, 9);
        System.out.println(asig1.getEvaluaciones());
        
        

	}

}
