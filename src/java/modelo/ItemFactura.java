package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@XmlRootElement
public class ItemFactura {
    private int      idItemFactura;
    private Factura  idFactura;   
    private Producto idProducto;  
    private int      cantidad;
    private double   precio;
    private double   subtotal;

    public ItemFactura() {}

    public ItemFactura(int idItemFactura, Factura idFactura,
                       Producto idProducto, int cantidad) {
        this.idItemFactura = idItemFactura;
        this.idFactura     = idFactura;
        this.idProducto    = idProducto;
        this.cantidad      = cantidad;
        this.precio        = idProducto.getPrecioConIva();
        this.subtotal      = this.precio * cantidad;
    }

    public int getIdItemFactura() { return idItemFactura; }
    public void setIdItemFactura(int idItemFactura) { this.idItemFactura = idItemFactura; }

    @XmlTransient
    public Factura getIdFactura() { return idFactura; }
    public void setIdFactura(Factura idFactura) { this.idFactura = idFactura; }

    public Producto getIdProducto() { return idProducto; }
    public void setIdProducto(Producto idProducto) { this.idProducto = idProducto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        recalcular();
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    private void recalcular() {
        if (idProducto != null) {
            this.precio   = idProducto.getPrecioConIva();
            this.subtotal = this.precio * cantidad;
        }
    }

    @Override
    public String toString() {
        return "ItemFactura{id=" + idItemFactura + ", producto="
            + (idProducto != null ? idProducto.getUnidad() : "null")
            + ", cantidad=" + cantidad + ", subtotal=" + subtotal + "}";
    }
}
