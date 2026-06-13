package datos;

import modelo.*;
import java.util.*;
import java.util.stream.Collectors;

public class DatosSimulados {

    // ── Contadores ────────────────────────────────────────────────────────
    private static int contadorFactura = 4;
    private static int contadorItem    = 8;
    private static int contadorPersona = 4;
    private static int contadorUsuario = 4;

    // ── Listas principales ────────────────────────────────────────────────
    private static final List<TipoPago>       tiposPago       = new ArrayList<>();
    private static final List<Clasificacion>  clasificaciones = new ArrayList<>();
    private static final List<Proveedores>    proveedores     = new ArrayList<>();
    private static final List<Producto>       productos       = new ArrayList<>();
    private static final List<Persona>        personas        = new ArrayList<>();
    private static final List<Rol>            roles           = new ArrayList<>();
    private static final List<Usuario>        usuarios        = new ArrayList<>();
    private static final List<Competencia>    competencias    = new ArrayList<>();
    private static final List<Factura>        facturas        = new ArrayList<>();
    private static final List<ItemFactura>    itemsFactura    = new ArrayList<>();

    // ── Tablas intermedias ────────────────────────────────────────────────
    private static final List<RolUsuario>     rolesUsuario    = new ArrayList<>();
    private static final List<RolCompetencia> rolesCompetencia= new ArrayList<>();

    static {
        cargarTiposPago();
        cargarClasificaciones();
        cargarProveedores();
        cargarProductos();
        cargarPersonas();
        cargarRoles();
        cargarUsuarios();
        cargarCompetencias();
        cargarRelaciones();
        cargarFacturasMuestra();
    }

    // ═════════════════════════════════════════════════════════════════════
    // CARGA INICIAL
    // ═════════════════════════════════════════════════════════════════════

    private static void cargarTiposPago() {
        tiposPago.add(new TipoPago(1, "Efectivo",       "Pago en efectivo al momento de la compra"));
        tiposPago.add(new TipoPago(2, "Tarjeta Débito", "Pago con tarjeta de débito bancaria"));
        tiposPago.add(new TipoPago(3, "Tarjeta Crédito","Pago con tarjeta de crédito"));
        tiposPago.add(new TipoPago(4, "Transferencia",  "Transferencia bancaria o pago móvil"));
    }

    private static void cargarClasificaciones() {
        clasificaciones.add(new Clasificacion(1, "Snacks y Frituras"));
        clasificaciones.add(new Clasificacion(2, "Bebidas Energéticas"));
        clasificaciones.add(new Clasificacion(3, "Conservas y Enlatados"));
        clasificaciones.add(new Clasificacion(4, "Congelados"));
        clasificaciones.add(new Clasificacion(5, "Lácteos"));
        clasificaciones.add(new Clasificacion(6, "Bebidas Hidratantes"));
    }

    private static void cargarProveedores() {
        proveedores.add(new Proveedores(1, "1790016919001", "022345678", "Ecuador", "pepsico.ec@proveedor.com",    "USD"));
        proveedores.add(new Proveedores(2, "1791234560001", "023456789", "Ecuador", "monster.ec@proveedor.com",   "USD"));
        proveedores.add(new Proveedores(3, "1792345670001", "024567890", "Ecuador", "realec@proveedor.com",       "USD"));
        proveedores.add(new Proveedores(4, "1793456780001", "025678901", "Ecuador", "congelados@proveedor.com",   "USD"));
        proveedores.add(new Proveedores(5, "1794567890001", "026789012", "Ecuador", "lacteos@proveedor.com",      "USD"));
        proveedores.add(new Proveedores(6, "1795678900001", "027890123", "Ecuador", "imperial@proveedor.com",     "USD"));
    }

    private static void cargarProductos() {
        Clasificacion snacks     = clasificaciones.get(0);
        Clasificacion bebEnerg   = clasificaciones.get(1);
        Clasificacion conservas  = clasificaciones.get(2);
        Clasificacion congelados = clasificaciones.get(3);
        Clasificacion lacteos    = clasificaciones.get(4);
        Clasificacion bebHid     = clasificaciones.get(5);

        Proveedores pepsico     = proveedores.get(0);
        Proveedores monsterProv = proveedores.get(1);
        Proveedores realProv    = proveedores.get(2);
        Proveedores congProv    = proveedores.get(3);
        Proveedores lactProv    = proveedores.get(4);
        Proveedores impProv     = proveedores.get(5);

        productos.add(new Producto(1,  50, 0.75, "Doritos 40g",               snacks,     pepsico,     true));
        productos.add(new Producto(2,  50, 0.75, "Cheetos 35g",               snacks,     pepsico,     true));
        productos.add(new Producto(3,  40, 1.25, "Tostitos 60g",              snacks,     pepsico,     true));
        productos.add(new Producto(4,  30, 1.80, "Monster Energy 473ml",      bebEnerg,   monsterProv, true));
        productos.add(new Producto(5,  30, 1.80, "220V Energy 500ml",         bebEnerg,   monsterProv, true));
        productos.add(new Producto(6,  60, 1.35, "Atún Real 170g",            conservas,  realProv,    true));
        productos.add(new Producto(7,  20, 3.50, "Nuggets Congelados 500g",   congelados, congProv,    true));
        productos.add(new Producto(8,  45, 0.90, "Imperial Menta/Limón 500ml",bebHid,     impProv,     true));
        productos.add(new Producto(9,  80, 0.95, "Litro de Leche Entera 1L",  lacteos,    lactProv,    false));
        productos.add(new Producto(10, 40, 1.10, "Yogurt Semidescremado 200ml",lacteos,   lactProv,    false));
    }

    private static void cargarPersonas() {
        personas.add(new Persona(1, "Admin",   "Sistema",   "0000000000", "0999999999", "admin@tienda.com"));
        personas.add(new Persona(2, "Carlos",  "Pérez",     "1712345678", "0987654321", "carlos@gmail.com"));
        personas.add(new Persona(3, "María",   "González",  "1798765432", "0976543210", "maria@gmail.com"));
        personas.add(new Persona(4, "Jeremy",  "Velasquez", "0951237718", "0993421322", "jeremy@correo.com"));
    }

    private static void cargarRoles() {
        roles.add(new Rol(1, "administrador", true));
        roles.add(new Rol(2, "vendedor",      true));
        roles.add(new Rol(3, "cliente",       true));
        roles.add(new Rol(4, "docente",       true));
        roles.add(new Rol(5, "estudiante",    true));
    }

    private static void cargarUsuarios() {
        Persona p1 = personas.get(0);
        Persona p2 = personas.get(1);
        Persona p3 = personas.get(2);
        Persona p4 = personas.get(3);

        Rol rolAdmin    = roles.get(0);
        Rol rolVendedor = roles.get(1);
        Rol rolCliente  = roles.get(2);

        usuarios.add(new Usuario(1, p1, "admin",   "admin123",  rolAdmin));
        usuarios.add(new Usuario(2, p2, "carlos",  "carlos123", rolVendedor));
        usuarios.add(new Usuario(3, p3, "maria",   "maria123",  rolCliente));
        usuarios.add(new Usuario(4, p4, "jeremy",  "jeremy123", rolCliente));
    }

    private static void cargarCompetencias() {
        Rol rolAdmin = roles.get(0);
        Rol rolVend  = roles.get(1);
        Rol rolCli   = roles.get(2);

        competencias.add(new Competencia(1, "Gestión de Inventario",
            "Permite administrar el stock de productos de la tienda", rolAdmin));
        competencias.add(new Competencia(2, "Emisión de Facturas",
            "Permite generar y emitir facturas de venta a clientes",  rolVend));
        competencias.add(new Competencia(3, "Consulta de Facturas",
            "Permite al cliente consultar sus facturas por DNI",       rolCli));
        competencias.add(new Competencia(4, "Registro de Proveedores",
            "Permite registrar y actualizar datos de proveedores",     rolAdmin));
        competencias.add(new Competencia(5, "Reportes de Ventas",
            "Generación de reportes mensuales de ventas",              rolAdmin));
        competencias.add(new Competencia(6, "Consulta de Competencias",
            "Permite consultar las competencias asignadas a su rol",   rolCli));
    }

    /**
     * Carga las tablas intermedias RolUsuario y RolCompetencia.
     * Debe llamarse después de cargarUsuarios() y cargarCompetencias().
     */
    private static void cargarRelaciones() {
        // ── RolUsuario: cada usuario se enlaza a su rol ──────────────────
        usuarios.stream()
            .filter(u -> u.getRol() != null)
            .forEach(u -> rolesUsuario.add(new RolUsuario(u.getRol(), u)));

        // ── RolCompetencia: cada competencia se enlaza a su rol ──────────
        competencias.stream()
            .filter(c -> c.getRol() != null)
            .forEach(c -> rolesCompetencia.add(new RolCompetencia(c.getRol(), c)));
    }

    private static void cargarFacturasMuestra() {
        Persona carlos  = personas.get(1);
        Persona maria   = personas.get(2);
        Persona jeremy  = personas.get(3);

        TipoPago efectivo      = tiposPago.get(0);
        TipoPago tarjetaDeb    = tiposPago.get(1);
        TipoPago transferencia = tiposPago.get(3);

        Factura f1 = new Factura(1, "1712345678001", carlos, efectivo, 0);
        ItemFactura i1 = new ItemFactura(1, f1, productos.get(0), 2);
        ItemFactura i2 = new ItemFactura(2, f1, productos.get(3), 1);
        f1.agregarItem(i1); f1.agregarItem(i2);
        facturas.add(f1); itemsFactura.add(i1); itemsFactura.add(i2);

        Factura f2 = new Factura(2, "1798765432001", maria, tarjetaDeb, 5);
        ItemFactura i3 = new ItemFactura(3, f2, productos.get(8), 2);
        ItemFactura i4 = new ItemFactura(4, f2, productos.get(9), 1);
        f2.agregarItem(i3); f2.agregarItem(i4);
        facturas.add(f2); itemsFactura.add(i3); itemsFactura.add(i4);

        Factura f3 = new Factura(3, "1712345678001", carlos, efectivo, 0);
        ItemFactura i5 = new ItemFactura(5, f3, productos.get(5), 3);
        ItemFactura i6 = new ItemFactura(6, f3, productos.get(2), 2);
        f3.agregarItem(i5); f3.agregarItem(i6);
        facturas.add(f3); itemsFactura.add(i5); itemsFactura.add(i6);

        Factura f4 = new Factura(4, "0951237718001", jeremy, transferencia, 10);
        ItemFactura i7 = new ItemFactura(7, f4, productos.get(1), 3);
        ItemFactura i8 = new ItemFactura(8, f4, productos.get(4), 2);
        f4.agregarItem(i7); f4.agregarItem(i8);
        facturas.add(f4); itemsFactura.add(i7); itemsFactura.add(i8);
    }

    // ═════════════════════════════════════════════════════════════════════
    // GETTERS DE LISTAS
    // ═════════════════════════════════════════════════════════════════════
    public static List<TipoPago>       getTiposPago()        { return tiposPago; }
    public static List<Clasificacion>  getClasificaciones()  { return clasificaciones; }
    public static List<Proveedores>    getProveedores()       { return proveedores; }
    public static List<Producto>       getProductos()         { return productos; }
    public static List<Persona>        getPersonas()          { return personas; }
    public static List<Rol>            getRoles()             { return roles; }
    public static List<Usuario>        getUsuarios()          { return usuarios; }
    public static List<Competencia>    getCompetencias()      { return competencias; }
    public static List<Factura>        getFacturas()          { return facturas; }
    public static List<ItemFactura>    getItemsFactura()      { return itemsFactura; }
    public static List<RolUsuario>     getRolesUsuario()      { return rolesUsuario; }
    public static List<RolCompetencia> getRolesCompetencia()  { return rolesCompetencia; }

    // ═════════════════════════════════════════════════════════════════════
    // GENERADORES DE ID
    // ═════════════════════════════════════════════════════════════════════
    public static int nuevoIdFactura()  { return ++contadorFactura; }
    public static int nuevoIdItem()     { return ++contadorItem; }
    public static int nuevoIdPersona()  { return ++contadorPersona; }
    public static int nuevoIdUsuario()  { return ++contadorUsuario; }

    public static Optional<Persona> buscarPersonaPorDni(String dni) {
        return personas.stream()
            .filter(p -> p.getDni().equals(dni))
            .findFirst();
    }

    public static Optional<Producto> buscarProductoPorId(int id) {
        return productos.stream()
            .filter(p -> p.getIdProducto() == id)
            .findFirst();
    }

    public static Optional<TipoPago> buscarTipoPagoPorId(int id) {
        return tiposPago.stream()
            .filter(t -> t.getIdTipoPago() == id)
            .findFirst();
    }

    public static Optional<Competencia> buscarCompetenciaPorId(int id) {
        return competencias.stream()
            .filter(c -> c.getIdCompetencias() == id)
            .findFirst();
    }

    public static Optional<Rol> buscarRolPorId(int id) {
        return roles.stream()
            .filter(r -> r.getIdRol() == id)
            .findFirst();
    }

    public static Optional<Usuario> autenticarUsuario(String user, String password) {
        return usuarios.stream()
            .filter(u -> u.siExiste(user, password))
            .findFirst();
    }

    public static Optional<Usuario> buscarUsuarioPorUser(String user) {
        return usuarios.stream()
            .filter(u -> u.getUser() != null && u.getUser().equalsIgnoreCase(user))
            .findFirst();
    }

    public static Optional<Usuario> buscarUsuarioPorId(int id) {
        return usuarios.stream()
            .filter(u -> u.getIdUsuario() == id)
            .findFirst();
    }

    public static Optional<Factura> buscarFacturaPorId(int id) {
        return facturas.stream()
            .filter(f -> f.getIdFactura() == id)
            .findFirst();
    }

    public static Optional<Clasificacion> buscarClasificacionPorId(int id) {
        return clasificaciones.stream()
            .filter(c -> c.getIdClasificacion() == id)
            .findFirst();
    }

    public static Optional<Proveedores> buscarProveedorPorId(int id) {
        return proveedores.stream()
            .filter(p -> p.getIdProveedor() == id)
            .findFirst();
    }

    // ── Búsquedas que retornan listas ─────────────────────────────────────

    public static List<Factura> buscarFacturasPorDni(String dni) {
        return facturas.stream()
            .filter(f -> f.getIdPersona() != null
                      && f.getIdPersona().getDni().equals(dni))
            .collect(Collectors.toList());
    }

    public static List<Usuario> buscarUsuariosPorRol(String rol) {
        return rolesUsuario.stream()
            .filter(ru -> ru.getIdRol() != null
                       && ru.getIdRol().getRol().equalsIgnoreCase(rol))
            .map(RolUsuario::getIdUsuario)
            .collect(Collectors.toList());
    }

    public static List<Competencia> buscarCompetenciasPorRolUsuario(String user) {
        return buscarUsuarioPorUser(user)
            .map(u -> rolesCompetencia.stream()
                .filter(rc -> rc.getIdRol() != null
                           && rc.getIdRol().getIdRol() == u.getRol().getIdRol())
                .map(RolCompetencia::getIdCompetencias)
                .collect(Collectors.toList()))
            .orElse(Collections.emptyList());
    }

    /**
     * Devuelve las competencias del rol asociado a ese DNI.
     */
    public static List<Competencia> buscarCompetenciasPorDni(String dni) {
        return buscarPersonaPorDni(dni)
            .flatMap(p -> usuarios.stream()
                .filter(u -> u.getIdPersona() != null
                          && u.getIdPersona().getDni().equals(p.getDni()))
                .findFirst())
            .map(u -> rolesCompetencia.stream()
                .filter(rc -> rc.getIdRol() != null
                           && rc.getIdRol().getIdRol() == u.getRol().getIdRol())
                .map(RolCompetencia::getIdCompetencias)
                .collect(Collectors.toList()))
            .orElse(Collections.emptyList());
    }

    public static List<Producto> buscarProductosDisponibles() {
        return productos.stream()
            .filter(p -> p.getStock() > 0)
            .collect(Collectors.toList());
    }
}
