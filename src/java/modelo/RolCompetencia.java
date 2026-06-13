package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@XmlRootElement
public class RolCompetencia {

    private Rol        idRol;
    private Competencia idCompetencias; 

    public RolCompetencia() {}

    public RolCompetencia(Rol idRol, Competencia idCompetencias) {
        this.idRol          = idRol;
        this.idCompetencias = idCompetencias;
    }

    @XmlTransient
    public Rol getIdRol() { return idRol; }
    public void setIdRol(Rol idRol) { this.idRol = idRol; }

    public Competencia getIdCompetencias() { return idCompetencias; }
    public void setIdCompetencias(Competencia idCompetencias) { this.idCompetencias = idCompetencias; }

    @Override
    public String toString() {
        return "RolCompetencia{rol=" + (idRol != null ? idRol.getRol() : "null")
             + ", competencia=" + (idCompetencias != null ? idCompetencias.getNombre() : "null") + "}";
    }
}
