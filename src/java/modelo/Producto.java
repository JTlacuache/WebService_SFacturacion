package modelo;

import java.util.List;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Producto {
    private int           idProducto;
    private int           stock;
    private double        precioUnitario;
    private String        unidad;
    private Clasificacion idClasificacion;   
    private Proveedores   idProveedor;       
    private boolean       iva;
    private List <ItemFactura> id_item_factura;

    public Producto() {}

    public Producto(int idProducto, int stock, double precioUnitario,
                    String unidad, Clasificacion idClasificacion,
                    Proveedores idProveedor, boolean iva) {
        this.idProducto      = idProducto;
        this.stock           = stock;
        this.precioUnitario  = precioUnitario;
        this.unidad          = unidad;
        this.idClasificacion = idClasificacion;
        this.idProveedor     = idProveedor;
        this.iva             = iva;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public Clasificacion getIdClasificacion() {
        return idClasificacion;
    }

    public void setIdClasificacion(Clasificacion idClasificacion) {
        this.idClasificacion = idClasificacion;
    }

    public Proveedores getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Proveedores idProveedor) {
        this.idProveedor = idProveedor;
    }

    public boolean isIva() {
        return iva;
    }

    public void setIva(boolean iva) {
        this.iva = iva;
    }

    public List<ItemFactura> getId_item_factura() {
        return id_item_factura;
    }

    public void setId_item_factura(List<ItemFactura> id_item_factura) {
        this.id_item_factura = id_item_factura;
    }
    
    

    //Precio con IVA incluido (15% Ecuador).
    public double getPrecioConIva() {
        return iva ? precioUnitario * 1.15 : precioUnitario;
    }

    @Override
    public String toString() {
        return "Producto{id=" + idProducto + ", unidad=" + unidad
            + ", precio=" + precioUnitario + ", iva=" + iva + "}";
    }
}
