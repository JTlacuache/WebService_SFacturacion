package modelo;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * Modelo Rol.
 *
 * Las relaciones con Usuario y Competencia se gestionan a través
 * de las clases intermedias:
 *
 *   Rol  ←──  RolUsuario     ──→  Usuario
 *   Rol  ←──  RolCompetencia ──→  Competencia
 *
 * Rol NO contiene List<Usuario> ni List<Competencia>.
 * Esas listas existen en DatosSimulados y se consultan
 * a través de los métodos de búsqueda por idRol.
 */
@XmlRootElement
public class Rol {

    private int     idRol;
    private String  rol;
    private boolean estado;

    public Rol() {}

    public Rol(int idRol, String rol, boolean estado) {
        this.idRol  = idRol;
        this.rol    = rol;
        this.estado = estado;
    }

    // ── Métodos del diagrama ──────────────────────────────────────────────
    public boolean siExisteRol(String rolBuscado) {
        return this.rol != null && this.rol.equalsIgnoreCase(rolBuscado);
    }

    public boolean estado(String rolBuscado) {
        return siExisteRol(rolBuscado) && this.estado;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────
    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Rol{id=" + idRol + ", rol=" + rol + ", estado=" + estado + "}";
    }
}
