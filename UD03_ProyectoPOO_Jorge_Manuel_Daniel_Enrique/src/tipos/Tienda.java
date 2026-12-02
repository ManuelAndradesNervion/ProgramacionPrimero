package tipos;

import java.util.Iterator;
import java.util.List;

public class Tienda {
	private List<Videojuego> catalogo;
	private List<Videojuego> ofertas;

	public Tienda(List<Videojuego> catalogo, List<Videojuego> ofertas) {
		if (catalogo.size() <= 0) {
			throw new IllegalArgumentException("No hay videojuegos en el catálogo");
		}
	}

	public void añadirVideojuego(Videojuego videojuego) {
		catalogo.add(videojuego);
	}

	public void eliminarVideojuego(Videojuego videojuego) {
		catalogo.remove(videojuego);
	}

	public String buscarVideojuego(String name) {
		String ans = "no se encontró el videojuego.";
		for (Videojuego videojuego : catalogo) {
			if (videojuego.getNombre().equals(name)) {
				ans = name;
				break;
			}
		}
		return ans;
	}

	public void mostrarCatalogo() {
		for (Videojuego videojuego : catalogo) {
			System.out.println(videojuego.getNombre());
		}
	}

	public void filtrarPorGenero(Videojuego videojuego) {

	}

	public List<Videojuego> getCatalogo() {
		return catalogo;
	}

	public void setCatalogo(List<Videojuego> catalogo) {
		this.catalogo = catalogo;
	}

	public List<Videojuego> getOfertas() {
		return ofertas;
	}

	public void setOfertas(List<Videojuego> ofertas) {
		this.ofertas = ofertas;
	}

}
