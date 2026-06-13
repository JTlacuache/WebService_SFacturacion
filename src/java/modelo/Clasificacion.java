package modelo;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Clasificacion {
    private int    idClasificacion;
    private String grupo;
    private List <Producto> id_producto;
    
    public Clasificacion() {}

    public Clasificacion(int idClasificacion, String grupo) {
        this.idClasificacion = idClasificacion;
        this.grupo           = grupo;
    }

    public int getIdClasificacion() {
        return idClasificacion;
    }

    public void setIdClasificacion(int idClasificacion) {
        this.idClasificacion = idClasificacion;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public List<Producto> getId_producto() {
        return id_producto;
    }

    public void setId_producto(List<Producto> id_producto) {
        this.id_producto = id_producto;
    }



    @Override
    public String toString() {
        return "Clasificacion{id=" + idClasificacion + ", grupo=" + grupo + "}";
    }
}
