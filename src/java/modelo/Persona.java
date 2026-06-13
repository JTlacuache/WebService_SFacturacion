package modelo;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Persona {
    private int idPersona;
    private String nombre;
    private String apellido;
    private String dni;
    private String celular;
    private String correo;
    private List <Factura> id_factura;
    private List <Usuario> id_usuario;

    public Persona() {}

    public Persona(int idPersona, String nombre, String apellido,
                   String dni, String celular, String correo) {
        this.idPersona = idPersona;
        this.nombre    = nombre;
        this.apellido  = apellido;
        this.dni       = dni;
        this.celular   = celular;
        this.correo    = correo;
    }

    public List<Factura> getId_factura() {
        return id_factura;
    }

    public void setId_factura(List<Factura> id_factura) {
        this.id_factura = id_factura;
    }

    public List<Usuario> getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(List<Usuario> id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
        
    //metodos
    public Persona buscarP(String dni) {
        if (this.dni != null && this.dni.equals(dni)) return this;
        return null;
    }

    public String nombreCompl(String dni) {
        if (this.dni != null && this.dni.equals(dni))
            return nombre + " " + apellido;
        return null;
    }
   

    @Override
    public String toString() {
        return "Persona{id=" + idPersona + ", nombre=" + nombre + " " + apellido + ", dni=" + dni + "}";
    }
}
