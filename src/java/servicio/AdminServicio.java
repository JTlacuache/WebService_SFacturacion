package servicio;

import datos.DatosSimulados;
import modelo.*;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.List;
import java.util.Optional;

/**
 * Web Service — Perfil ADMINISTRADOR.
 *
 * Todos los buscadores delegaron a DatosSimulados que ahora
 * usa Stream + Optional internamente.
 *
 * Operaciones adicionales respecto al cliente:
 *   - Ver / agregar cualquier entidad del sistema
 *   - Consultar competencias propias con re-autenticación
 */
@WebService(serviceName = "AdminServicio")
public class AdminServicio {

    // ── Autenticación ────────────────────────────────────────────────────
    @WebMethod(operationName = "autenticar")
    public String autenticar(
            @WebParam(name = "user")     String user,
            @WebParam(name = "password") String password) {
        return DatosSimulados.autenticarUsuario(user, password)
            .map(u -> "OK:" + u.getRol().getRol() + ":" + u.getIdUsuario())
            .orElse("ERROR: Credenciales invalidas");
    }

    /**
     * El administrador reautentica sus credenciales para ver
     * las competencias asignadas a su rol.
     */
    @WebMethod(operationName = "consultarMisCompetencias")
    public List<Competencia> consultarMisCompetencias(
            @WebParam(name = "user")     String user,
            @WebParam(name = "password") String password) {
        return DatosSimulados.autenticarUsuario(user, password)
            .map(u -> DatosSimulados.buscarCompetenciasPorRolUsuario(u.getUser()))
            .orElse(java.util.Collections.emptyList());
    }

    // ── Tipos de Pago ────────────────────────────────────────────────────
    @WebMethod(operationName = "listarTiposPago")
    public List<TipoPago> listarTiposPago() {
        return DatosSimulados.getTiposPago();
    }

    @WebMethod(operationName = "agregarTipoPago")
    public String agregarTipoPago(
            @WebParam(name = "tipo")    String tipo,
            @WebParam(name = "descrip") String descrip) {
        List<TipoPago> lista = DatosSimulados.getTiposPago();
        lista.add(new TipoPago(lista.size() + 1, tipo, descrip));
        return "OK: TipoPago '" + tipo + "' agregado con ID " + lista.size();
    }

    // ── Clasificaciones ──────────────────────────────────────────────────
    @WebMethod(operationName = "listarClasificaciones")
    public List<Clasificacion> listarClasificaciones() {
        return DatosSimulados.getClasificaciones();
    }

    @WebMethod(operationName = "agregarClasificacion")
    public String agregarClasificacion(@WebParam(name = "grupo") String grupo) {
        List<Clasificacion> lista = DatosSimulados.getClasificaciones();
        lista.add(new Clasificacion(lista.size() + 1, grupo));
        return "OK: Clasificacion '" + grupo + "' agregada con ID " + lista.size();
    }

    // ── Proveedores ──────────────────────────────────────────────────────
    @WebMethod(operationName = "listarProveedores")
    public List<Proveedores> listarProveedores() {
        return DatosSimulados.getProveedores();
    }

    @WebMethod(operationName = "agregarProveedor")
    public String agregarProveedor(
            @WebParam(name = "ruc")      String ruc,
            @WebParam(name = "telefono") String telefono,
            @WebParam(name = "pais")     String pais,
            @WebParam(name = "correo")   String correo,
            @WebParam(name = "moneda")   String moneda) {
        List<Proveedores> lista = DatosSimulados.getProveedores();
        lista.add(new Proveedores(lista.size() + 1, ruc, telefono, pais, correo, moneda));
        return "OK: Proveedor con RUC '" + ruc + "' agregado con ID " + lista.size();
    }

    // ── Productos ────────────────────────────────────────────────────────
    @WebMethod(operationName = "listarProductos")
    public List<Producto> listarProductos() {
        return DatosSimulados.getProductos();
    }

    @WebMethod(operationName = "agregarProducto")
    public String agregarProducto(
            @WebParam(name = "stock")           int     stock,
            @WebParam(name = "precioUnitario")  double  precioUnitario,
            @WebParam(name = "unidad")          String  unidad,
            @WebParam(name = "idClasificacion") int     idClasificacion,
            @WebParam(name = "idProveedor")     int     idProveedor,
            @WebParam(name = "iva")             boolean iva) {

        Optional<Clasificacion> clas = DatosSimulados.buscarClasificacionPorId(idClasificacion);
        Optional<Proveedores>   prov = DatosSimulados.buscarProveedorPorId(idProveedor);

        if (!clas.isPresent()) return "ERROR: Clasificacion ID " + idClasificacion + " no encontrada";
        if (!prov.isPresent()) return "ERROR: Proveedor ID "     + idProveedor     + " no encontrado";

        List<Producto> lista = DatosSimulados.getProductos();
        lista.add(new Producto(lista.size() + 1, stock, precioUnitario,
                               unidad, clas.get(), prov.get(), iva));
        return "OK: Producto '" + unidad + "' agregado con ID " + lista.size();
    }

    @WebMethod(operationName = "actualizarStockProducto")
    public String actualizarStockProducto(
            @WebParam(name = "idProducto") int idProducto,
            @WebParam(name = "nuevoStock") int nuevoStock) {
        return DatosSimulados.buscarProductoPorId(idProducto)
            .map(p -> { p.setStock(nuevoStock);
                        return "OK: Stock actualizado para " + p.getUnidad(); })
            .orElse("ERROR: Producto ID " + idProducto + " no encontrado");
    }

    // ── Competencias ─────────────────────────────────────────────────────
    @WebMethod(operationName = "listarCompetencias")
    public List<Competencia> listarCompetencias() {
        return DatosSimulados.getCompetencias();
    }

    @WebMethod(operationName = "agregarCompetencia")
    public String agregarCompetencia(
            @WebParam(name = "nombre")      String nombre,
            @WebParam(name = "descripcion") String descripcion,
            @WebParam(name = "idRol")       int    idRol) {

        Optional<Rol> rol = DatosSimulados.buscarRolPorId(idRol);
        if (!rol.isPresent()) return "ERROR: Rol ID " + idRol + " no encontrado";

        List<Competencia>    listaC = DatosSimulados.getCompetencias();
        List<RolCompetencia> listaRC = DatosSimulados.getRolesCompetencia();

        Competencia nueva = new Competencia(listaC.size() + 1, nombre, descripcion, rol.get());
        listaC.add(nueva);
        listaRC.add(new RolCompetencia(rol.get(), nueva));
        return "OK: Competencia '" + nombre + "' agregada con ID " + nueva.getIdCompetencias();
    }

    // ── Facturas ─────────────────────────────────────────────────────────
    @WebMethod(operationName = "listarTodasFacturas")
    public List<Factura> listarTodasFacturas() {
        return DatosSimulados.getFacturas();
    }

    @WebMethod(operationName = "buscarFacturasPorDni")
    public List<Factura> buscarFacturasPorDni(@WebParam(name = "dni") String dni) {
        return DatosSimulados.buscarFacturasPorDni(dni);
    }

    @WebMethod(operationName = "buscarFacturaPorId")
    public Factura buscarFacturaPorId(@WebParam(name = "idFactura") int idFactura) {
        return DatosSimulados.buscarFacturaPorId(idFactura).orElse(null);
    }

    // ── Usuarios ─────────────────────────────────────────────────────────
    @WebMethod(operationName = "listarTodosUsuarios")
    public List<Usuario> listarTodosUsuarios() {
        return DatosSimulados.getUsuarios();
    }

    @WebMethod(operationName = "listarClientesPorRol")
    public List<Usuario> listarPorRol(@WebParam(name = "rol") String rol) {
        return DatosSimulados.buscarUsuariosPorRol(rol);
    }

    @WebMethod(operationName = "buscarUsuarioPorId")
    public Usuario buscarUsuarioPorId(@WebParam(name = "idUsuario") int idUsuario) {
        return DatosSimulados.buscarUsuarioPorId(idUsuario).orElse(null);
    }

    @WebMethod(operationName = "agregarUsuario")
    public String agregarUsuario(
            @WebParam(name = "nombre")   String nombre,
            @WebParam(name = "apellido") String apellido,
            @WebParam(name = "dni")      String dni,
            @WebParam(name = "celular")  String celular,
            @WebParam(name = "correo")   String correo,
            @WebParam(name = "user")     String user,
            @WebParam(name = "password") String password,
            @WebParam(name = "idRol")    int    idRol) {

        if (DatosSimulados.buscarPersonaPorDni(dni).isPresent())
            return "ERROR: Ya existe una persona con DNI " + dni;

        Optional<Rol> rol = DatosSimulados.buscarRolPorId(idRol);
        if (!rol.isPresent()) return "ERROR: Rol ID " + idRol + " no encontrado";

        Persona p = new Persona(DatosSimulados.nuevoIdPersona(),
                                nombre, apellido, dni, celular, correo);
        DatosSimulados.getPersonas().add(p);

        Usuario u = new Usuario(DatosSimulados.nuevoIdUsuario(),
                                p, user, password, rol.get());
        DatosSimulados.getUsuarios().add(u);

        // Registrar en tabla intermedia RolUsuario
        DatosSimulados.getRolesUsuario().add(new RolUsuario(rol.get(), u));

        return "OK: Usuario '" + user + "' creado con ID " + u.getIdUsuario()
             + " y rol '" + rol.get().getRol() + "'";
    }

    // ── Roles ─────────────────────────────────────────────────────────────
    @WebMethod(operationName = "listarRoles")
    public List<Rol> listarRoles() {
        return DatosSimulados.getRoles();
    }

    // ── RolUsuario / RolCompetencia (tablas intermedias) ──────────────────
    @WebMethod(operationName = "listarRolesUsuario")
    public List<RolUsuario> listarRolesUsuario() {
        return DatosSimulados.getRolesUsuario();
    }

    @WebMethod(operationName = "listarRolesCompetencia")
    public List<RolCompetencia> listarRolesCompetencia() {
        return DatosSimulados.getRolesCompetencia();
    }
}
