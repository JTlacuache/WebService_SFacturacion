package modelo;

import javax.xml.bind.annotation.XmlRootElement;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

@XmlRootElement
public class Factura {
    private int        idFactura;
    private String     ruc;
    private Persona    idPersona; 
    private Date       fecha;
    private TipoPago   idTipoPago; 
    private double     descuento;
    private double     total;
    private List<ItemFactura> items; 

    public Factura() {
        this.items = new ArrayList<>();
        this.fecha = new Date();
    }

    public Factura(int idFactura, String ruc, Persona idPersona,
                   TipoPago idTipoPago, double descuento) {
        this.idFactura  = idFactura;
        this.ruc        = ruc;
        this.idPersona  = idPersona;
        this.fecha      = new Date();
        this.idTipoPago = idTipoPago;
        this.descuento  = descuento;
        this.items      = new ArrayList<>();
        this.total      = 0;
    }

    public void calcularTotal() {
        double suma = 0;
        for (ItemFactura item : items) {
            suma += item.getSubtotal();
        }
        this.total = suma - (suma * (descuento / 100));
    }

    public void agregarItem(ItemFactura item) {
        this.items.add(item);
        calcularTotal();
    }

    public int getIdFactura() { 
        return idFactura; }
    public void setIdFactura(int idFactura) { 
        this.idFactura = idFactura; }

    public String getRuc() { 
        return ruc; }
    public void setRuc(String ruc) { 
        this.ruc = ruc; }

    public Persona getIdPersona() { 
        return idPersona; }
    public void setIdPersona(Persona idPersona) { 
        this.idPersona = idPersona; }

    public Date getFecha() { 
        return fecha; }
    public void setFecha(Date fecha) { 
        this.fecha = fecha; }

    public TipoPago getIdTipoPago() { 
        return idTipoPago; }
    public void setIdTipoPago(TipoPago idTipoPago) { 
        this.idTipoPago = idTipoPago; }

    public double getDescuento() { 
        return descuento; }
    public void setDescuento(double descuento) {
        this.descuento = descuento;
        calcularTotal();
    }

    public double getTotal() { 
        return total; }
    
    public void setTotal(double total) {
        if (items != null && !items.isEmpty()) {
            calcularTotal();
        } else {
            this.total = total;
        }
    }

    public List<ItemFactura> getItems() { return items; }
    public void setItems(List<ItemFactura> items) {
        this.items = items;
        calcularTotal();
    }

    @Override
    public String toString() {
        return "Factura{id=" + idFactura + ", ruc=" + ruc
            + ", persona=" + (idPersona != null ? idPersona.getDni() : "null")
            + ", total=" + total + "}";
    }
}
