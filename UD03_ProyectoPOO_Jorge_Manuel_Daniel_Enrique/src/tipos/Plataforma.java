package tipos;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {

	private List<Usuario> usuarios;
	private List<Videojuego> videojuegos;
	private Tienda tienda;

	public Plataforma(List<Usuario> usuarios, List<Videojuego> videojuegos, Tienda tienda) {
		this.usuarios = usuarios;
		this.videojuegos = videojuegos;
		this.tienda = tienda;
	}

	public List<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(List<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public List<Videojuego> getVideojuegos() {
		return videojuegos;
	}

	public void setVideojuegos(List<Videojuego> videojuegos) {
		this.videojuegos = videojuegos;
	}

	public Tienda getTienda() {
		return tienda;
	}

	public void setTienda(Tienda tienda) {
		this.tienda = tienda;
	}

	public void registrarUsuario(Usuario usuario) {
		for (Usuario usuario2 : usuarios) {
			if (usuario2.getId().equals(usuario.getId())) {
				return;
			}
		}
		usuarios.add(usuario);
	}

	public void eliminarUsuario(Integer id) {
		for (Usuario usuario2 : usuarios) {
			if (usuario2.getId().equals(id)) {
				usuarios.remove(usuario2);
				break;
			}
		}
	}

	public Usuario buscarUsuarioPorId(Integer id) {
		for (Usuario usuario : usuarios) {
			if (usuario.getId().equals(id)) {
				return usuario;
			}
		}
		return null;
	}

	public Usuario buscarUsuarioPorApodo(String apodo) {
		for (Usuario usuario : usuarios) {
			if (usuario.getApodo().equals(apodo)) {
				return usuario;
			}
		}
		return null;
	}

	public Usuario buscarUsuarioPorEmail(String email) {
		for (Usuario usuario : usuarios) {
			if (usuario.getEmail().equals(email)) {
				return usuario;
			}
		}
		return null;
	}

	public void mostrarUsuarios() {
		for (Usuario usuario : usuarios) {
			System.out.println(usuario);
		}
	}

	public Boolean existeUsuario(Integer id) {
		Boolean ans = false;
		for (Usuario usuario : usuarios) {
			if (usuario.getId().equals(id)) {
				ans = true;
				break;
			}
		}
		return ans;
	}

	public Boolean modificarUsuario(Integer id, String nombre, String apellidos, String apodo, String email,
			Double saldo) {
		Boolean ans = false;
		for (Usuario usuario2 : usuarios) {
			if (id.equals(usuario2.getId())) {
				usuario2.ModificarDatos(nombre, apellidos, apodo, email, saldo);
				ans = true;
				break;
			}
		}
		return ans;
	}

	public void anadirVideojuego(Videojuego videojuego) {
		tienda.añadirVideojuego(videojuego);
		videojuegos.add(videojuego);
	}

	public Boolean eliminarVideojuego(Integer id) {
		Videojuego videojuego = buscarVideojuegoPorId(id);

		if (videojuego == null) {
			return false;
		}

		videojuego.setDescuento(false);
		videojuegos.remove(videojuego);
		tienda.eliminarVideojuego(videojuego);

		return true;
	}

	public Videojuego buscarVideojuegoPorId(Integer id) {
		for (Videojuego videojuego : videojuegos) {
			if (videojuego.getId().equals(id)) {
				return videojuego;
			}
		}
		return null;
	}

	public Videojuego buscarVideojuegoPorNombre(String nombre) {
		return tienda.buscaVideojuego(nombre);
	}

	public void mostrarVideojuegos() {
		for (Videojuego videojuego : videojuegos) {
			System.out.println(videojuego.mostrarInformacion());
		}
	}

	public Boolean existeVideojuego(Integer id) {
		return buscarVideojuegoPorId(id) != null;
	}

	public Boolean modificarVideojuego(Integer id, String nombre, Double precio, String genero, Double puntuacion,
			Integer duracionAprox, Boolean descuento) {

		Videojuego videojuego = buscarVideojuegoPorId(id);

		if (videojuego == null || nombre == null || nombre.isBlank() || precio == null || precio < 0 || genero == null
				|| genero.isBlank() || puntuacion == null || puntuacion < 0 || duracionAprox == null
				|| duracionAprox < 0 || descuento == null) {
			return false;
		}

		videojuego.setNombre(nombre);
		videojuego.setPrecio(precio);
		videojuego.setGenero(genero);
		videojuego.setPuntuacion(puntuacion);
		videojuego.setDuracionAprox(duracionAprox);
		videojuego.setDescuento(descuento);

		return true;
	}

	public void mostrarCatalogo() {
		tienda.getCatalogo();
	}

	public void mostrarOfertas() {
		System.out.println(tienda.videojuegosOferta());
	}

	public List<Videojuego> filtrarPorGenero(String genero) {
		return tienda.filtraGenero(genero);
	}

	public Boolean anadirOferta(Integer idVideojuego) {
		Videojuego videojuego = buscarVideojuegoPorId(idVideojuego);

		if (videojuego == null || videojuego.getDescuento()) {
			return false;
		}

		videojuego.setDescuento(true);
		return true;
	}

	public Boolean eliminarOferta(Integer idVideojuego) {
		Videojuego videojuego = buscarVideojuegoPorId(idVideojuego);

		if (videojuego == null || !videojuego.getDescuento()) {
			return false;
		}

		videojuego.setDescuento(false);
		return true;
	}

	public Boolean comprarVideojuego(Integer idUsuario, Integer idVideojuego) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);
		Videojuego videojuego = buscarVideojuegoPorId(idVideojuego);

		if (usuario == null || videojuego == null) {
			return false;
		}

		return usuario.comprarVideojuego(videojuego);
	}

	public Boolean comprobarPropiedadJuego(Integer idUsuario, Integer idVideojuego) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null) {
			return false;
		}

		return usuario.comprobarPropiedadJuego(idVideojuego);
	}

	public Double consultarSaldo(Integer idUsuario) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null) {
			return null;
		}

		return usuario.getSaldo();
	}

	public Boolean anadirSaldo(Integer idUsuario, Double cantidad) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null || cantidad == null || cantidad <= 0) {
			return false;
		}

		usuario.anadirSaldo(cantidad);
		return true;
	}

	public List<JuegoBiblioteca> obtenerJuegosAdquiridos(Integer idUsuario) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca == null) {
			return null;
		}

		return biblioteca.getVideojuegos();
	}

	public Double calcularGastoTotal(Integer idUsuario) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null) {
			return null;
		}

		return usuario.calcularGastoTotal();
	}

	public Biblioteca buscarBibliotecaUsuario(Integer idUsuario) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null) {
			return null;
		}

		return usuario.getBiblioteca();
	}

	public void mostrarBiblioteca(Integer idUsuario) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca != null) {
			biblioteca.mostrarJuegos();
		}
	}

	public void mostrarJuegosFavoritos(Integer idUsuario) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca != null) {
			biblioteca.mostrarJuegosFav();
		}
	}

	public JuegoBiblioteca buscarJuegoBiblioteca(Integer idUsuario, Integer idVideojuego) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca == null) {
			return null;
		}

		for (JuegoBiblioteca juego : biblioteca.getVideojuegos()) {
			if (juego.getVideojuego().getId().equals(idVideojuego)) {
				return juego;
			}
		}

		return null;
	}

	public Double calcularValorBiblioteca(Integer idUsuario) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca == null) {
			return null;
		}

		return biblioteca.valorTotalBiblioteca();
	}

	public Double calcularHorasJugadas(Integer idUsuario) {
		Biblioteca biblioteca = buscarBibliotecaUsuario(idUsuario);

		if (biblioteca == null) {
			return null;
		}

		return biblioteca.valorTotalHorasJugadas();
	}

	public Boolean anadirAmigo(Integer idUsuario, Integer idAmigo) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);
		Usuario amigo = buscarUsuarioPorId(idAmigo);

		if (usuario == null || amigo == null || idUsuario.equals(idAmigo) || usuario.getBiblioteca() == null
				|| buscarAmigo(idUsuario, idAmigo)) {
			return false;
		}

		usuario.addAmigo(amigo);
		return true;
	}

	public Boolean eliminarAmigo(Integer idUsuario, Integer idAmigo) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);
		Usuario amigo = buscarUsuarioPorId(idAmigo);

		if (usuario == null || amigo == null || !buscarAmigo(idUsuario, idAmigo)) {
			return false;
		}

		usuario.delAmigo(amigo);
		return true;
	}

	public void mostrarAmigos(Integer idUsuario) {
		System.out.println(buscarUsuarioPorId(idUsuario));
	}

	public Boolean buscarAmigo(Integer idUsuario, Integer idAmigo) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);
		Usuario amigo = buscarUsuarioPorId(idAmigo);

		if (usuario == null || amigo == null || usuario.getBiblioteca() == null) {
			return false;
		}

		return usuario.getAmigos().contains(amigo);
	}

	public String mostrarEstadisticasUsuario(Integer idUsuario) {
		Usuario usuario = buscarUsuarioPorId(idUsuario);

		if (usuario == null) {
			return "Usuario no encontrado.";
		}

		return usuario.mostrarEstadisticas();
	}

	public String mostrarEstadisticasPlataforma() {
		Videojuego popular = videojuegoMasPopular();
		Videojuego masJugado = videojuegoMasJugado();

		return "Usuarios registrados: " + contarUsuarios() + "\nVideojuegos disponibles: " + contarVideojuegos()
				+ "\nIngresos totales: " + calcularIngresosTotales() + "€" + "\nVideojuego más popular: "
				+ (popular == null ? "Ninguno" : popular.getNombre()) + "\nVideojuego más jugado: "
				+ (masJugado == null ? "Ninguno" : masJugado.getNombre());
	}

	public Integer contarUsuarios() {
		return usuarios.size();
	}

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	public Double calcularIngresosTotales() {
		Double total = 0.0;

		for (Usuario usuario : usuarios) {
			total += usuario.calcularGastoTotal();
		}

		return total;
	}

	public Videojuego videojuegoMasPopular() {
		Videojuego masPopular = null;
		Integer maxUsuarios = 0;

		for (Videojuego videojuego : videojuegos) {
			Integer propietarios = 0;

			for (Usuario usuario : usuarios) {
				if (usuario.comprobarPropiedadJuego(videojuego.getId())) {
					propietarios++;
				}
			}

			if (propietarios > maxUsuarios) {
				maxUsuarios = propietarios;
				masPopular = videojuego;
			}
		}

		return masPopular;
	}

	public Videojuego videojuegoMasJugado() {
		Videojuego masJugado = null;
		Double maxHoras = 0.0;

		for (Videojuego videojuego : videojuegos) {
			Double horasTotales = 0.0;

			for (Usuario usuario : usuarios) {
				Biblioteca biblioteca = usuario.getBiblioteca();

				if (biblioteca != null) {
					for (JuegoBiblioteca juego : biblioteca.getVideojuegos()) {
						if (juego.getVideojuego().getId().equals(videojuego.getId())) {
							horasTotales += juego.getHorasJugadas();
						}
					}
				}
			}

			if (horasTotales > maxHoras) {
				maxHoras = horasTotales;
				masJugado = videojuego;
			}
		}

		return masJugado;
	}

	public Integer primeraVentanaDePrecioObjetivo(Integer longitud, Double objetivo) {
		if (longitud == null || longitud <= 0 || objetivo == null || longitud > videojuegos.size()) {
			return -1;
		}
		Integer res = -1;
		for (int i = 0; i <= videojuegos.size() - longitud; i++) {
			Double suma = 0.0;
			for (int j = i; j < i + longitud; j++) {
				suma += videojuegos.get(j).getPrecio();
			}
			if (suma >= objetivo) {
				res = i;
				break;
			}
		}
		return res;
	}

	public List<Usuario> comparoAmigos(Integer id, Usuario us1) {

		List<Usuario> list = new ArrayList<Usuario>();

		for (int i = 0; i < buscarUsuarioPorId(id).getAmigos().size(); i++) {

			if (buscarUsuarioPorId(id).getAmigos().contains(us1.getAmigos().get(i))) {

				list.add(us1.getAmigos().get(i));

			}

		}

		return list;
	}

	public boolean multijugadorAlternado() {
		boolean ans = false;
		for (int i = 0; i < tienda.getCatalogo().size() - 1; i++) {
			boolean j1 = tienda.getCatalogo().get(i).getMultijugador();
			boolean j2 = tienda.getCatalogo().get(i + 1).getMultijugador();
			if (j1 && !j2 || !j1 && j2) {
				ans = true;
			} else {
				return ans;
			}
		}
		return ans;
	}

	public static Boolean catalogoCasiCrecientePorPrecio(List<Videojuego> catalogo) {
		Boolean res = true;
		Integer rupturas = 0;
		if (catalogo.size() >= 2) {
			for (int i = 1; i < catalogo.size(); i++) {
				Double e = catalogo.get(i).getPrecio();
				Double anterior = catalogo.get(i - 1).getPrecio();
				if (e <= anterior) {
					rupturas++;
					if (rupturas > 1) {
						break;
					}
				}
			}
			if (rupturas > 1) {
				res = false;
			}
		}
		return res;
	}
}
