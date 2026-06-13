package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@XmlRootElement
public class RolUsuario {

    private Rol     idRol;
    private Usuario idUsuario; 

    public RolUsuario() {}

    public RolUsuario(Rol idRol, Usuario idUsuario) {
        this.idRol     = idRol;
        this.idUsuario = idUsuario;
    }

    @XmlTransient
    public Rol getIdRol() { return idRol; }
    public void setIdRol(Rol idRol) { this.idRol = idRol; }

    public Usuario getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Usuario idUsuario) { this.idUsuario = idUsuario; }

    @Override
    public String toString() {
        return "RolUsuario{rol=" + (idRol != null ? idRol.getRol() : "null")
             + ", usuario=" + (idUsuario != null ? idUsuario.getUser() : "null") + "}";
    }
}
