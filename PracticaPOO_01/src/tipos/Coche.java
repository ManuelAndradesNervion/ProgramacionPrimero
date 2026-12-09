package tipos;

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
			throw new IllegalArgumentException("Hay algo vacío.");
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
		if (modelo == null || modelo.isBlank()) {
			throw new IllegalArgumentException("El modelo no puede estar vacío.");
		}
		this.modelo = modelo;
	}

	public Integer getKilometros() {
		return kilometros;
	}

	public void setKilometros(Integer kilometros) {
		if (kilometros == null || kilometros < 0) {
			throw new IllegalArgumentException("Los kilómetros no pueden estar vacíos o estar en negativo.");
		}
		this.kilometros = kilometros;
	}

	public Double getCosteReparacion() {
		return costeReparacion;
	}

	public void setCosteReparacion(Double costeReparacion) {
		if (costeReparacion == null || costeReparacion < 0) {
			throw new IllegalArgumentException("El coste de reparación no puede estar vacío o estar en negativo.");
		}
		this.costeReparacion = costeReparacion;
	}

	public String getTipoAveria() {
		return tipoAveria;
	}

	public void setTipoAveria(String tipoAveria) {
		if (tipoAveria == null || tipoAveria.isBlank()) {
			throw new IllegalArgumentException("El tipo de avería no puede estar vacío.");
		}
		this.tipoAveria = tipoAveria;
	}

	public String getMatricula() {
		return matricula;
	}

	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", modelo=" + modelo + ", kilometros=" + kilometros
				+ ", costeReparacion=" + costeReparacion + ", tipoAveria=" + tipoAveria + "]";
	}

	public void aplicarDescuento(Double porcentaje) {
		if (porcentaje == null || porcentaje < 0.0 || porcentaje > 100.0) {
			throw new IllegalArgumentException("El porcentaje está mal.");
		}
		this.costeReparacion -= this.costeReparacion * (porcentaje) / 100;
	}
}
