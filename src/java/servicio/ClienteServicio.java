package servicio;

import datos.DatosSimulados;
import modelo.*;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Web Service — Perfil CLIENTE / VENDEDOR.
 *
 * El cliente puede:
 *   - Ver competencias (todas o por ID)
 *   - Consultar SUS competencias re-autenticándose
 *   - Crear y consultar sus facturas (por DNI)
 */
@WebService(serviceName = "ClienteServicio")
public class ClienteServicio {

    // ── Autenticación ────────────────────────────────────────────────────
    @WebMethod(operationName = "autenticar")
    public String autenticar(
            @WebParam(name = "user")     String user,
            @WebParam(name = "password") String password) {
        return DatosSimulados.autenticarUsuario(user, password)
            .map(u -> "OK:" + u.getRol().getRol() + ":" + u.getIdPersona().getDni())
            .orElse("ERROR: Credenciales invalidas");
    }

    // ── Competencias ─────────────────────────────────────────────────────

    @WebMethod(operationName = "listarCompetencias")
    public List<Competencia> listarCompetencias() {
        return DatosSimulados.getCompetencias();
    }

    @WebMethod(operationName = "buscarCompetenciaPorId")
    public Competencia buscarCompetenciaPorId(
            @WebParam(name = "idCompetencia") int idCompetencia) {
        return DatosSimulados.buscarCompetenciaPorId(idCompetencia).orElse(null);
    }

    /**
     * El cliente reautentica sus credenciales para ver las competencias
     * asignadas al rol de su usuario.
     * Usa RolCompetencia como tabla intermedia para obtenerlas.
     */
    @WebMethod(operationName = "consultarMisCompetencias")
    public List<Competencia> consultarMisCompetencias(
            @WebParam(name = "user")     String user,
            @WebParam(name = "password") String password) {
        return DatosSimulados.autenticarUsuario(user, password)
            .map(u -> DatosSimulados.buscarCompetenciasPorRolUsuario(u.getUser()))
            .orElse(Collections.emptyList());
    }

    // ── Facturas del cliente ──────────────────────────────────────────────

    @WebMethod(operationName = "listarMisFacturas")
    public List<Factura> listarMisFacturas(@WebParam(name = "dni") String dni) {
        return DatosSimulados.buscarFacturasPorDni(dni);
    }

    @WebMethod(operationName = "buscarMiFacturaPorId")
    public Factura buscarMiFacturaPorId(
            @WebParam(name = "idFactura") int    idFactura,
            @WebParam(name = "dni")       String dni) {
        return DatosSimulados.buscarFacturaPorId(idFactura)
            .filter(f -> f.getIdPersona() != null
                      && f.getIdPersona().getDni().equals(dni))
            .orElse(null);
    }

    @WebMethod(operationName = "crearFactura")
    public String crearFactura(
            @WebParam(name = "dni")          String dni,
            @WebParam(name = "ruc")          String ruc,
            @WebParam(name = "idTipoPago")   int    idTipoPago,
            @WebParam(name = "descuento")    double descuento,
            @WebParam(name = "idsProductos") String idsProductos,
            @WebParam(name = "cantidades")   String cantidades) {

        Optional<Persona>  persona  = DatosSimulados.buscarPersonaPorDni(dni);
        Optional<TipoPago> tipoPago = DatosSimulados.buscarTipoPagoPorId(idTipoPago);

        if (!persona.isPresent())
            return "ERROR: No se encontro una persona con DNI " + dni;
        if (!tipoPago.isPresent())
            return "ERROR: TipoPago ID " + idTipoPago + " no encontrado";

        String[] arrIds  = idsProductos.split(",");
        String[] arrCant = cantidades.split(",");
        if (arrIds.length != arrCant.length)
            return "ERROR: La cantidad de productos no coincide con las cantidades";

        // Validar todos los productos antes de crear nada
        for (int i = 0; i < arrIds.length; i++) {
            int idP; int c;
            try {
                idP = Integer.parseInt(arrIds[i].trim());
                c   = Integer.parseInt(arrCant[i].trim());
            } catch (NumberFormatException e) {
                return "ERROR: Formato invalido en productos o cantidades";
            }
            Optional<Producto> p = DatosSimulados.buscarProductoPorId(idP);
            if (!p.isPresent()) return "ERROR: Producto ID " + idP + " no encontrado";
            if (p.get().getStock() < c)
                return "ERROR: Stock insuficiente para '" + p.get().getUnidad()
                     + "' (disponible: " + p.get().getStock() + ")";
        }

        // Crear factura y agregar ítems
        int nuevoId = DatosSimulados.nuevoIdFactura();
        Factura factura = new Factura(nuevoId, ruc, persona.get(), tipoPago.get(), descuento);

        IntStream.range(0, arrIds.length).forEach(i -> {
            int idP = Integer.parseInt(arrIds[i].trim());
            int c   = Integer.parseInt(arrCant[i].trim());
            Producto prod = DatosSimulados.buscarProductoPorId(idP).get();
            prod.setStock(prod.getStock() - c);
            ItemFactura item = new ItemFactura(DatosSimulados.nuevoIdItem(), factura, prod, c);
            factura.agregarItem(item);
            DatosSimulados.getItemsFactura().add(item);
        });

        DatosSimulados.getFacturas().add(factura);
        return "OK: Factura #" + nuevoId + " creada. Total: $"
             + String.format(java.util.Locale.US, "%.2f", factura.getTotal());
    }

    // ── Productos disponibles ─────────────────────────────────────────────
    @WebMethod(operationName = "listarProductosDisponibles")
    public List<Producto> listarProductosDisponibles() {
        return DatosSimulados.buscarProductosDisponibles();
    }

    @WebMethod(operationName = "listarTiposPago")
    public List<TipoPago> listarTiposPago() {
        return DatosSimulados.getTiposPago();
    }
}
