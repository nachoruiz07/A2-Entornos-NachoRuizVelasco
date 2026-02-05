package Centro_Educativo;

public class Aula {
	private int numero;
	private int capacidad;
	
	public Aula(int numero, int capacidad) {
		super();
		this.numero = numero;
		this.capacidad = capacidad;
	}

	public int getNumero() {
		return numero;
	}

	public int getCapacidad() {
		return capacidad;
	}

	@Override
	public String toString() {
		return "Aula [numero=" + numero + ", capacidad=" + capacidad + "]";
	}
	
}
