package tipos;

import java.util.Objects;

public class Videojuego {

	private final String codigo;
	private String titulo;
	private Integer horasJugadas;
	private Double precio;
	private String genero;

	public Videojuego(String codigo, String titulo, Integer horasJugadas, Double precio, String genero) {
		if (codigo == null || codigo.isBlank() || titulo == null || titulo.isBlank() || horasJugadas == null
				|| horasJugadas < 0 || precio == null || precio < 0 || genero == null || genero.isBlank()) {
			throw new IllegalArgumentException("Hay al menos 1 dato inválido.");
		}
		this.codigo = codigo;
		this.titulo = titulo;
		this.horasJugadas = horasJugadas;
		this.precio = precio;
		this.genero = genero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getHorasJugadas() {
		return horasJugadas;
	}

	public void setHorasJugadas(Integer horasJugadas) {
		this.horasJugadas = horasJugadas;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getCodigo() {
		return codigo;
	}

	public double aplicarRebaja(Double porcentaje) {
		if (porcentaje == null || porcentaje < 0 || porcentaje > 100) {
			throw new IllegalArgumentException("Porcentaje está vacío o es inválido.");
		}
		return precio -= precio * (porcentaje / 100);
	}

	public Double calcularPrecioConDescuentoSocio() {
		return precio * 0.85;
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Videojuego other = (Videojuego) obj;
		return Objects.equals(codigo, other.codigo);
	}

	@Override
	public String toString() {
		return "Videojuego [codigo=" + codigo + ", titulo=" + titulo + ", horasJugadas=" + horasJugadas + ", precio="
				+ precio + ", genero=" + genero + "]";
	}

}
