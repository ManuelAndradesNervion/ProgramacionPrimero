package tipos;

import java.util.ArrayList;
import java.util.List;

public class Taller {

	private String nombre;
	private List<Coche> coches;

	public Taller(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del taller no puede estar vacío.");
		}
		this.nombre = nombre;
		this.coches = new ArrayList<>();
	}

	public Taller(String nombre, List<Coche> coches) {
		if (nombre == null || nombre.isBlank() || coches == null || coches.isEmpty()) {
			throw new IllegalArgumentException("Datos del taller no válidos.");
		}
		this.nombre = nombre;
		this.coches = new ArrayList<>(coches);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del taller no puede estar vacío.");
		}
		this.nombre = nombre;
	}

	public List<Coche> getCoches() {
		return coches;
	}

	public void agregarCoche(Coche c) {
		if (c == null || coches.contains(c)) {
			throw new IllegalArgumentException("El coche a añadir es nulo o ya está en la lista.");
		}
		coches.add(c);
	}

	public boolean eliminarCoche(String matricula) {
		if (matricula == null || matricula.isBlank()) {
			return false;
		}
		for (int i = 0; i < coches.size(); i++) {
			if (coches.get(i).getMatricula().equalsIgnoreCase(matricula)) {
				coches.remove(i);
				return true;
			}
		}
		return false;
	}

	@Override
	public String toString() {
		return "Taller [nombre=" + nombre + ", coches=" + coches + "]";
	}

	public String clasificarMantenimiento(String matricula) {
		String ans = "No encontrado.";
		if (matricula == null || matricula.isBlank()) {
			return ans;
		} else {
			for (Coche coche : coches) {
				if (coche.getMatricula().equalsIgnoreCase(matricula)) {
					if (coche.getCosteReparacion() >= 500.0 || coche.getKilometros() >= 200000) {
						ans = "URGENTE";
					} else if (coche.getKilometros() >= 100000) {
						ans = "REVISION";
					} else {
						ans = "NORMAL";
					}
				}
			}
		}
		return ans;
	}

	public void imprimirGraficoCostes(int eurosPorAsterisco) {
		if (eurosPorAsterisco <= 0) {
			throw new IllegalArgumentException("Los Euros por asterisco no pueden ser negativos.");
		} else {
			for (Coche coche : coches) {
				int asteriscos = (int) (coche.getCosteReparacion() / eurosPorAsterisco);
				System.out.print(coche.getMatricula() + ": ");
				for (int i = 0; i < asteriscos; i++) {
					System.out.print("*");
				}
				System.out.println();
			}
		}
	}

	public Coche primeroPendienteRevision(int intervalo, int margen) {
		Coche encontrado = null;
		if (intervalo <= 0 || margen < 0 || margen >= intervalo) {
			throw new IllegalArgumentException("Ni intérvalo ni margen pueden estar vacíos.");
		} else {
			for (Coche coche : coches) {
				int resto = coche.getKilometros() % intervalo;
				int kilometrosFaltantes = intervalo - resto;
				if (kilometrosFaltantes <= margen || (resto == 0 && coche.getKilometros() > 0)) {
					encontrado = coche;
					break;
				}
			}
			return encontrado;
		}
	}

	public double getCosteTotalRecursivo() {
		return getCosteTotalRecursivo(0);
	}

	private double getCosteTotalRecursivo(int indice) {
		double res = 0.0;
		if (indice == coches.size()) {
			return res;
		} else {
			return coches.get(indice).getCosteReparacion() + getCosteTotalRecursivo(indice + 1);
		}
	}

	public boolean esCosteCasiCreciente() {
		boolean res = true;
		int contadorRupturas = 0;
		for (int i = 1; i < coches.size(); i++) {
			if (coches.get(i - 1).getCosteReparacion() >= coches.get(i).getCosteReparacion()) {
				contadorRupturas++;
				if (contadorRupturas >= 2) {
					res = false;
					break;
				}
			}
		}
		return res;
	}

	public int primeraVentanaObjetivo(int longitud, double objetivo) {
		int indiceEncontrado = -1;
		if (longitud <= 0 || objetivo < 0) {
			throw new IllegalArgumentException("Datos incorrectos.");
		} else if (longitud > coches.size()) {
			return indiceEncontrado;
		} else {
			for (int i = 0; i <= coches.size() - longitud; i++) {
				double suma = 0.0;
				for (int j = 0; j < longitud; j++) {
					suma += coches.get(i + j).getCosteReparacion();
				}
				if (suma >= objetivo) {
					indiceEncontrado = i;
					break;
				}
			}
		}
		return indiceEncontrado;
	}

	public boolean alternatesRepairCost(double threshold) {
		if (threshold <= 0) {
			throw new IllegalArgumentException("Threshold must be greater than zero.");
		}
		boolean result = true;
		for (int i = 1; i < coches.size(); i++) {
			boolean prevExpensive = coches.get(i - 1).getCosteReparacion() >= threshold;
			boolean currExpensive = coches.get(i).getCosteReparacion() >= threshold;
			if (prevExpensive == currExpensive) {
				result = false;
				break;
			}
		}
		return result;
	}
}