package tipos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Videojuego {
	private String nombre;
	private Double precio;
	private final Integer id;
	private String genero;
	private final LocalDate fechaLanzamiento;
	private Double puntuacion;
	private final Boolean multijugador;
	private Integer duracionAprox;
	private final String desarrolladora;
	private Boolean descuento = false;
	private Long antiguedad;

	public Videojuego(String nombre, Double precio, Integer id, String genero, LocalDate fechaLanzamiento,
			Double puntuacion, Boolean multijugador, Integer duracionAprox, String desarrolladora) {
		if (nombre == null || nombre.isBlank() || desarrolladora == null || desarrolladora.isBlank() || genero == null
				|| genero.isBlank()) {
			throw new IllegalArgumentException("Datos obligatorios");
		}
		if (precio == null || id == null || id.equals(0) || precio < 0 || puntuacion < 0) {
			throw new IllegalArgumentException(
					"No tiene precio, ID, el precio es negativo o la puntuacion es negativa.");
		}
		if (multijugador == null) {
			throw new IllegalArgumentException("Debe inlcuir su jugabilidad");
		}
		if (fechaLanzamiento == null) {
			throw new IllegalArgumentException("Tiene que haber fecha de lanzamiento");
		}
		this.nombre = nombre;
		this.precio = precio;
		this.id = id;
		this.genero = genero;
		this.fechaLanzamiento = fechaLanzamiento;
		this.multijugador = multijugador;
		this.desarrolladora = desarrolladora;
		setPuntuacion(puntuacion);
		setDuracionAprox(duracionAprox);
		this.antiguedad = getAntiguedad();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public Double getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(Double puntuacion) {
		this.puntuacion = puntuacion;
	}

	public Integer getDuracionAprox() {
		return duracionAprox;
	}

	public void setDuracionAprox(Integer duracionAprox) {
		this.duracionAprox = duracionAprox;
	}

	public Integer getId() {
		return id;
	}

	public LocalDate getFechaLanzamiento() {
		return fechaLanzamiento;
	}

	public Boolean getMultijugador() {
		return multijugador;
	}

	public String getDesarrolladora() {
		return desarrolladora;
	}

	public Boolean getDescuento() {
		return descuento;
	}

	public void setDescuento(Boolean descuento) {
		this.descuento = descuento;
	}

	public Double precioDescuentoIVA() {
		if (descuento) {
			return precio * 0.79;
		}
		return precio;
	}

	public Long getAntiguedad() {
		return getFechaLanzamiento().until(LocalDate.now(), ChronoUnit.YEARS);
	}

	public Boolean esGratis() {
		if (getPrecio() == 0) {
			return true;
		}
		return false;
	}

	public String esAntiguo() {
		String ans = "";
		if (antiguedad < 1 && antiguedad < 0) {
			ans = "NUEVO";
		} else if (antiguedad < 3 && antiguedad > 0) {
			ans = "CASI NUEVO";
		} else if (antiguedad < 5 && antiguedad > 0) {
			ans = "NO MUY VIEJO";
		} else if (antiguedad < 10 && antiguedad > 0) {
			ans = "VIEJO YA";
		} else if (antiguedad < 15 && antiguedad > 0) {
			ans = "VIEJO DE COJONES";
		} else if (antiguedad < 20 && antiguedad > 0) {
			ans = "NO ESTABA NI VIVO";
		} else {
			ans = "ES EL WOW?";
		}
		return ans;
	}

	public String mostrarInformacion() {
		String ans = "";

		ans += "ID: " + getId() + "\n";
		ans += "Nombre: " + getNombre() + "\n";
		ans += "Desarrolladora: " + getDesarrolladora() + "\n";
		ans += "Género: " + getGenero() + "\n";
		ans += "Precio: " + getPrecio() + "€\n";
		ans += "Puntuación: " + getPuntuacion() + "/10\n";
		ans += "Fecha de lanzamiento: " + getFechaLanzamiento() + "\n";
		ans += "Antigüedad: " + getAntiguedad() + " años\n";
		ans += "Duración aproximada: " + getDuracionAprox() + " horas\n";
		ans += "Multijugador: " + (getMultijugador() ? "Sí" : "No") + "\n";
		ans += "Descuento: " + (getDescuento() ? "Sí" : "No") + "\n";
		ans += "Precio final: " + precioDescuentoIVA() + "€";

		return ans;
	}

	@Override
	public String toString() {
		return "Videojuego [nombre=" + nombre + ", precio=" + precio + ", id=" + id + ", genero=" + genero
				+ ", fechaLanzamiento=" + fechaLanzamiento + ", puntuacion=" + puntuacion + ", multijugador="
				+ multijugador + ", duracionAprox=" + duracionAprox + ", desarrolladora=" + desarrolladora
				+ ", descuento=" + descuento + ", antiguedad=" + antiguedad + ", getNombre()=" + getNombre()
				+ ", getPrecio()=" + getPrecio() + ", getGenero()=" + getGenero() + ", getPuntuacion()="
				+ getPuntuacion() + ", getDuracionAprox()=" + getDuracionAprox() + ", getId()=" + getId()
				+ ", getFechaLanzamiento()=" + getFechaLanzamiento() + ", getMultijugador()=" + getMultijugador()
				+ ", getDesarrolladora()=" + getDesarrolladora() + ", getDescuento()=" + getDescuento()
				+ ", precioDescuentoIVA()=" + precioDescuentoIVA() + ", getAntiguedad()=" + getAntiguedad()
				+ ", esGratis()=" + esGratis() + ", esAntiguo()=" + esAntiguo() + ", mostrarInformacion()="
				+ mostrarInformacion() + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(antiguedad, desarrolladora, fechaLanzamiento, genero, id, multijugador, nombre);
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
		return Objects.equals(antiguedad, other.antiguedad) && Objects.equals(desarrolladora, other.desarrolladora)
				&& Objects.equals(fechaLanzamiento, other.fechaLanzamiento) && Objects.equals(genero, other.genero)
				&& Objects.equals(id, other.id) && Objects.equals(multijugador, other.multijugador)
				&& Objects.equals(nombre, other.nombre);
	}

}