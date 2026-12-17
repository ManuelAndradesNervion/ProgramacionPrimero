package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {
	private String nombre;
	private List<Videojuego> videojuegos;

	public Ludoteca(String nombre) {
		this.nombre = nombre;
		this.videojuegos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos);
	}

	public Videojuego buscarVideojuego(String codigo) {
		Videojuego ans = null;
		if (codigo != null) {
			for (Videojuego videojuego : videojuegos) {
				if (videojuego.getCodigo().equals(codigo)) {
					ans = videojuego;
					break;
				}
			}
		}
		return ans;
	}

	public Boolean agregarVideojuego(Videojuego videojuego) {
		Boolean ans = false;
		if (videojuego != null && buscarVideojuego(videojuego.getCodigo()) == null) {
			videojuegos.add(videojuego);
			ans = true;
		}
		return ans;
	}

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> pendientes = new ArrayList<>();
		for (Videojuego videojuego : videojuegos) {
			if (videojuego.getCompletado() == false) {
				pendientes.add(videojuego);
			}
		}
		return pendientes;
	}

	public Videojuego masJugado() {
		Videojuego ans = null;
		Integer valorActMinutos = -1;
		if (videojuegos != null) {
			for (int i = 0; i < videojuegos.size(); i++) {
				if (videojuegos.get(i).getMinutosJugados() > valorActMinutos) {
					valorActMinutos = videojuegos.get(i).getMinutosJugados();
					ans = videojuegos.get(i);
				}
			}
		}
		return ans;
	}

	public Integer contarParejas(Integer objetivo) {
		Integer parejasValidas = 0;
		if (videojuegos.size() >= 2 && objetivo != null) {
			for (int i = 0; i < videojuegos.size(); i++) {
				for (int j = i + 1; j < videojuegos.size(); j++) { // hago que el valor sea i + 1 para que siempre j
																	// vaya 1 por delante, evitando que se pueda sumar 2
																	// veces el mismo juego y que se pueda sumar la
																	// misma pareja pero en distinto orden.
					if (videojuegos.get(i).getMinutosJugados() + videojuegos.get(j).getMinutosJugados() == objetivo) {
						parejasValidas++;
					}
				}
			}
		}
		return parejasValidas;
	}

	public Integer mayorRachaCreciente() {
		Integer maxRacha = 1;
		if (!videojuegos.isEmpty()) {
			Integer rachaActual = 1;
			maxRacha = 1;
			for (int i = 1; i < videojuegos.size(); i++) {
				Videojuego videojuego1 = videojuegos.get(i - 1);
				Videojuego videojuego2 = videojuegos.get(i);
				if (videojuego2.getMinutosJugados() > videojuego1.getMinutosJugados()) {
					rachaActual++;
					if (rachaActual > maxRacha) {
						maxRacha = rachaActual;
					}
				} else {
					rachaActual = 1;
				}
			}
		}
		return maxRacha;
	}

	public Integer contarCompletadosRecursivo() {
		return auxiliarRecursividad(0);
	}

	private Integer auxiliarRecursividad(Integer indice) {
		Integer ans = 0;
		if (indice >= videojuegos.size()) { // Este método es el caso base.
			ans = 0;
		} else {
			if (videojuegos.get(indice).getCompletado() == true) { // sumamos 1 si está completado y pasamos al
																	// siguiente.
				ans += 1;
			} else {
				ans += 0;
			}
			ans += auxiliarRecursividad(indice + 1);
		}
		return ans;
	}

	public Videojuego firstLocalMaximum() {
		Videojuego ans = null;
		if (videojuegos.size() >= 3) {
			for (int i = 2; i < videojuegos.size(); i++) {
				Videojuego videogame1 = videojuegos.get(i - 2);
				Videojuego videogame2 = videojuegos.get(i - 1);
				Videojuego videogame3 = videojuegos.get(i);
				if (videogame2.getMinutosJugados() > videogame1.getMinutosJugados()
						&& videogame2.getMinutosJugados() > videogame3.getMinutosJugados()) {
					ans = videogame2;
					break;
				}
			}
		}
		return ans;
	}
}
