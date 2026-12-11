package tipos;

import java.util.Objects;

public class Coche {

	private final String matricula;
	private String modelo;
	private Integer kilometros;
	private Double costeReparacion;
	private String tipoAveria;

	public Coche(String matricula, String modelo, Integer kilometros, Double costeReparacion, String tipoAveria) {
		if (matricula == null || matricula.isBlank() || modelo == null || modelo.isBlank() || kilometros == null
				|| kilometros < 0 || costeReparacion == null || costeReparacion < 0.0 || tipoAveria == null
				|| tipoAveria.isBlank()) {
			throw new IllegalArgumentException("Hay algo vacío o dato inválido.");
		}
		this.matricula = matricula;
		this.modelo = modelo;
		this.kilometros = kilometros;
		this.costeReparacion = costeReparacion;
		this.tipoAveria = tipoAveria;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getKilometros() {
		return kilometros;
	}

	public void setKilometros(Integer kilometros) {
		this.kilometros = kilometros;
	}

	public Double getCosteReparacion() {
		return costeReparacion;
	}

	public void setCosteReparacion(Double costeReparacion) {
		this.costeReparacion = costeReparacion;
	}

	public String getTipoAveria() {
		return tipoAveria;
	}

	public void setTipoAveria(String tipoAveria) {
		this.tipoAveria = tipoAveria;
	}

	public String getMatricula() {
		return matricula;
	}

	public Double aplicarDescuento(Double porcentaje) {
		if (porcentaje == null || porcentaje < 0 || porcentaje > 100) {
			throw new IllegalArgumentException("El porcentaje está mal.");
		}
		return costeReparacion -= costeReparacion * (porcentaje) / 100;
	}

	public Double calcularPrecioConIva() {
		return costeReparacion * 1.21;
	}

	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", modelo=" + modelo + ", kilometros=" + kilometros
				+ ", costeReparacion=" + costeReparacion + ", tipoAveria=" + tipoAveria + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(matricula);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coche other = (Coche) obj;
		return Objects.equals(matricula, other.matricula);
	}

}