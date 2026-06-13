package modelo;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Proveedores {
    private int    idProveedor;
    private String ruc;
    private String telefono;
    private String pais;
    private String correo;
    private String moneda;
    private List <Producto> id_producto;

    public Proveedores() {}

    public Proveedores(int idProveedor, String ruc, String telefono,
                       String pais, String correo, String moneda) {
        this.idProveedor = idProveedor;
        this.ruc         = ruc;
        this.telefono    = telefono;
        this.pais        = pais;
        this.correo      = correo;
        this.moneda      = moneda;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public List<Producto> getId_producto() {
        return id_producto;
    }

    public void setId_producto(List<Producto> id_producto) {
        this.id_producto = id_producto;
    }

    

    @Override
    public String toString() {
        return "Proveedores{id=" + idProveedor + ", ruc=" + ruc + ", pais=" + pais + "}";
    }
}
