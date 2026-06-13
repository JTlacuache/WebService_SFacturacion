package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@XmlRootElement
public class Usuario {

    private int     idUsuario;
    private Persona idPersona;
    private String  user;
    private String  password;
    private Rol     rol;

    public Usuario() {}

    public Usuario(int idUsuario, Persona idPersona,
                   String user, String password, Rol rol) {
        this.idUsuario = idUsuario;
        this.idPersona = idPersona;
        this.user      = user;
        this.password  = password;
        this.rol       = rol;
    }

    // ── Método del diagrama ───────────────────────────────────────────────
    public boolean siExiste(String user, String password) {
        return this.user != null && this.user.equals(user)
            && this.password != null && this.password.equals(password);
    }

    // ── Getters / Setters ─────────────────────────────────────────────────
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public Persona getIdPersona() { return idPersona; }
    public void setIdPersona(Persona idPersona) { this.idPersona = idPersona; }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    /** @XmlTransient — la contraseña nunca viaja en la respuesta SOAP */
    @XmlTransient
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String toString() {
        return "Usuario{id=" + idUsuario + ", user=" + user
            + ", persona=" + (idPersona != null ? idPersona.getNombre() : "null")
            + ", rol=" + (rol != null ? rol.getRol() : "null") + "}";
    }
}
