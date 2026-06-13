package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 * Modelo Competencia.
 *
 * Relación según el diagrama:
 *   Competencia ──→ Rol  (a través de RolCompetencia)
 *
 * El campo 'rol' se serializa normalmente (Rol es plano, sin listas).
 * La referencia de vuelta Rol → Competencia NO existe en Rol,
 * así que no hay ciclo circular.
 */
@XmlRootElement
public class Competencia {

    private int    idCompetencias;
    private String nombre;
    private String descripcion;
    private Rol    rol;

    public Competencia() {}

    public Competencia(int idCompetencias, String nombre,
                       String descripcion, Rol rol) {
        this.idCompetencias = idCompetencias;
        this.nombre         = nombre;
        this.descripcion    = descripcion;
        this.rol            = rol;
    }

    // ── Método del diagrama ───────────────────────────────────────────────
    public boolean siExisteComp(String nombreBuscado) {
        return this.nombre != null && this.nombre.equalsIgnoreCase(nombreBuscado);
    }

    // ── Getters / Setters ─────────────────────────────────────────────────
    public int getIdCompetencias() { return idCompetencias; }
    public void setIdCompetencias(int idCompetencias) { this.idCompetencias = idCompetencias; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String toString() {
        return "Competencia{id=" + idCompetencias + ", nombre=" + nombre + "}";
    }
}
