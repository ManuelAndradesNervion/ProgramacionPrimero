package tipos;

import java.util.List;

public class Biblioteca {
	private final Integer id;
	private String nombre;
	private String usuario;
	private List<JuegoBiblioteca> videojuegos;
	private List<Usuario> amigos;

	public Biblioteca(Integer id, String nombre, String usuario, List<JuegoBiblioteca> videojuegos,
			List<Usuario> amigos) {
		if (id == null || id.equals(0) || nombre == null || nombre.isBlank() || usuario == null || usuario.isBlank()
				|| videojuegos == null || videojuegos.isEmpty() || amigos == null || amigos.isEmpty()) {

			throw new IllegalArgumentException("Datos obligatorios");

		}
		this.id = id;
		this.nombre = nombre;
		this.usuario = usuario;
		this.videojuegos = videojuegos;
		this.amigos = amigos;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public List<JuegoBiblioteca> getVideojuegos() {
		return videojuegos;
	}

	public void setVideojuegos(List<JuegoBiblioteca> videojuegos) {
		this.videojuegos = videojuegos;
	}

	public List<Usuario> getAmigos() {
		return amigos;
	}

	public void setAmigos(List<Usuario> amigos) {
		this.amigos = amigos;
	}

	public Integer getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void addVideojuego(JuegoBiblioteca videojuego) {
		videojuegos.add(videojuego);
	}

	public void delVideojuego(JuegoBiblioteca videojuego) {
		videojuegos.remove(videojuego);
	}

	public String searchVideojuego(Integer n) {
		String ans = "";
		for (JuegoBiblioteca v : videojuegos) {
			if (v.getVideojuego().getId().equals(n)) {
				ans = v.getVideojuego().getNombre();
			}
		}
		return ans;
	}

	public String searchVideojuego(String nombre) {
		String ans = "No está en la biblioteca.";
		for (JuegoBiblioteca v : videojuegos) {
			if (v.getVideojuego().getNombre().equals(nombre)) {
				ans = v.getVideojuego().getNombre();
			}
		}
		return ans;
	}

	public void mostrarJuegos() {
		for (JuegoBiblioteca juego : videojuegos) {
			System.out.println(juego.getVideojuego().getNombre());
		}
	}

	public void mostrarJuegosFav() {
		for (JuegoBiblioteca juego : videojuegos) {
			if (juego.getFavorito()) {
				System.out.println(juego.getVideojuego().getNombre());
			}
		}
	}

	public Double valorTotalBiblioteca() {
		Double ans = 0.0;
		for (JuegoBiblioteca juego : videojuegos) {
			ans += juego.getVideojuego().getPrecio();
		}
		return ans;
	}

	public Double valorTotalHorasJugadas() {
		Double ans = 0.0;
		for (JuegoBiblioteca juego : videojuegos) {
			ans += juego.getHorasJugadas();
		}
		return ans;
	}

	public void addAmigo(Usuario amigo) {
		amigos.add(amigo);
	}

	public void delAmigo(Usuario amigo) {
		amigos.remove(amigo);
	}

	public void mostrarAmigos() {
		for (Usuario usuario : amigos) {
			System.out.println(usuario);
		}
	}
}
