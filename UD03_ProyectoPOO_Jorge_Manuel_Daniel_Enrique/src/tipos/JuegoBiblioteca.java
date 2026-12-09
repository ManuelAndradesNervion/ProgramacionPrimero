package tipos;



import java.time.LocalDate;



public class JuegoBiblioteca {

	private Videojuego videojuego;

	private final LocalDate fechaAdquisicion;

	private Double horasJugadas;

	private Boolean favorito;

	private Boolean instalado;

	private Double precioCompra;



	public JuegoBiblioteca(Videojuego videojuego, LocalDate fechaAdquisicion, Double horasJugadas, Boolean favorito,

			Boolean instalado, Double precioCompra) {

		this.videojuego = videojuego;

		this.fechaAdquisicion = fechaAdquisicion;

		this.horasJugadas = horasJugadas;

		this.favorito = favorito;

		this.instalado = instalado;

		this.setPrecioCompra(precioCompra);

	}



	public Videojuego getVideojuego() {

		return videojuego;

	}



	public void setVideojuego(Videojuego videojuego) {

		this.videojuego = videojuego;

	}



	public Double getHorasJugadas() {

		return horasJugadas;

	}



	public void setHorasJugadas(Double horasJugadas) {

		this.horasJugadas = horasJugadas;

	}



	public Boolean getFavorito() {

		return favorito;

	}



	public void setFavorito(Boolean favorito) {

		this.favorito = favorito;

	}



	public Boolean getInstalado() {

		return instalado;

	}



	public void setInstalado(Boolean instalado) {

		this.instalado = instalado;

	}



	public LocalDate getFechaAdquisicion() {

		return fechaAdquisicion;

	}



	public void anadeHora(Double h) {

		this.horasJugadas += h;

	}



	public void marcaFav(Boolean favorito) {

		if (favorito) {

			this.favorito = favorito;

		} else {

			this.favorito = false;

		}

	}



	public String mostrarInformacion() {

		String ans = "";



		ans += videojuego.mostrarInformacion() + "\n";

		ans += "Fecha de adquisición: " + fechaAdquisicion + "\n";

		ans += "Horas jugadas: " + horasJugadas + "\n";

		ans += "Favorito: " + (favorito ? "Sí" : "No") + "\n";

		ans += "Instalado: " + (instalado ? "Sí" : "No");



		return ans;

	}



	public void cambiarEstadoInstalacion() {

		instalado = !instalado;

	}



	public Double getPrecioCompra() {

		return precioCompra;

	}



	public void setPrecioCompra(Double precioCompra) {

		this.precioCompra = precioCompra;

	}

}