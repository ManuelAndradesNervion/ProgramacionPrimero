package tipos;

import java.util.ArrayList;
import java.util.List;

public class Taller {

	private String nombre;
	private List<Coche> coches;

	public Taller(String nombre) {
		if (nombre.equals(null) || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del taller no puede estar vacío.");
		}
		this.nombre = nombre;
		this.coches = new ArrayList<>();
	}

	public Taller(String nombre, List<Coche> coches) {
		if (nombre.equals(null) || nombre.isBlank() || coches == null || coches.isEmpty()) {
			throw new IllegalArgumentException("Datos del taller no válidos.");
		}
		this.nombre = nombre;
		this.coches = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Coche> getCoches() {
		return coches;
	}

	public void addCoches(Coche coche) {
		coches.add(coche);
	}

}
