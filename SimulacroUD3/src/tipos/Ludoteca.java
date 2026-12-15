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
		Integer ans = 0;
		for (int i = 0; i < videojuegos.size(); i++) {
			ans++;
		}
		return ans;
	}

	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> pendientes = new ArrayList<>();
		for (Videojuego videojuego : videojuegos) {
			if (videojuego.getCompletado().equals(false)) {
				pendientes.add(videojuego);
			}
		}
		return pendientes;
	}

	public Videojuego masJugado() {
		Integer minutos = 0;
		Videojuego res = null;
		if (videojuegos != null) {
			for (Videojuego videojuego : videojuegos) {
				if (res == null || videojuego.getMinutosJugados() > minutos) {
					res = videojuego;
					minutos = videojuego.getMinutosJugados();
				}
			}
		}
		return res;
	}
}
