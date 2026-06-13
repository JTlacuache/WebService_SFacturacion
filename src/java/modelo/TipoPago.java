package modelo;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class TipoPago {
    private int idTipoPago;
    private List <Factura> id_factura;
    private String tipo;
    private String descrip;

    public TipoPago() {}

    public TipoPago(int idTipoPago, String tipo, String descrip) {
        this.idTipoPago = idTipoPago;
        this.tipo = tipo;
        this.descrip = descrip;
    }

    public List<Factura> getId_factura() {
        return id_factura;
    }

    public void setId_factura(List<Factura> id_factura) {
        this.id_factura = id_factura;
    }

    public int getIdTipoPago() {
        return idTipoPago;
    }

    public void setIdTipoPago(int idTipoPago) {
        this.idTipoPago = idTipoPago;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }
    
    

    @Override
    public String toString() {
        return "TipoPago{id=" + idTipoPago + ", tipo=" + tipo + "}";
    }
}
