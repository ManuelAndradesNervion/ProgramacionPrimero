package tipos;

import java.time.LocalDate;
import java.util.Objects;

public class Usuario {

    private final Integer id;
    private String nombre;
    private String apellidos;
    private String apodo;
    private String email;
    private final LocalDate fechaNacimiento;
    private final LocalDate fechaRegistro;
    private Double saldo;

    public Usuario(Integer id, String nombre, String apellidos, String apodo, String email, LocalDate fechaNacimiento,
            LocalDate fechaRegistro, Double saldo) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.apodo = apodo;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaRegistro = fechaRegistro;
        this.saldo = saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getApodo() {
        return apodo;
    }

    public void setApodo(String apodo) {
        this.apodo = apodo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Integer getId() {
        return id;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void ModificarDatos(String nombre, String apellido, String apodo, String email, Double saldo) {
        setApellidos(apellido);
        setApodo(apodo);
        setNombre(nombre);
        setEmail(email);
        setSaldo(saldo);
    }

    public void anadirSaldo(Double saldo) {
        this.saldo += saldo;
    }

    public String mostrarInformacion() {
        String ans = "";

        ans += "ID: " + getId() + "\n";
        ans += "Nombre: " + getNombre() + "\n";
        ans += "Apellido: " + getApellidos() + "\n";
        ans += "Apodo: " + getApodo() + "\n";
        ans += "Saldo: " + getSaldo() + "€\n";
        ans += "Fecha de registro: " + getFechaRegistro() + "\n";
        ans += "Fecha de nacimiento: " + getFechaNacimiento() + "\n";
        ans += "Email: " + getEmail() + "\n";

        return ans;
    }

    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", apodo=" + apodo + ", email="
                + email + ", fechaNacimiento=" + fechaNacimiento + ", fechaRegistro=" + fechaRegistro + ", saldo="
                + saldo + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(apellidos, apodo, email, fechaNacimiento, fechaRegistro, id, nombre, saldo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Usuario other = (Usuario) obj;
        return Objects.equals(apellidos, other.apellidos) && Objects.equals(apodo, other.apodo)
                && Objects.equals(email, other.email) && Objects.equals(fechaNacimiento, other.fechaNacimiento)
                && Objects.equals(fechaRegistro, other.fechaRegistro) && Objects.equals(id, other.id)
                && Objects.equals(nombre, other.nombre) && Objects.equals(saldo, other.saldo);
    }

}