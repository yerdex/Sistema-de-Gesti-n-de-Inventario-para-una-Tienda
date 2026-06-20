/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mostrador;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Yeremi
 */
public class Mostrador {

    /**
     * @param args the command line arguments
     */
            private static ArrayList<Producto> ListaProductos = new ArrayList<>();
            private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do{
            mostrarMenu();
            opcion = leerOpcion();
            procesarOpcion(opcion);
        }while(opcion!=0);
        
    }
    private static int leerOpcion() {
        try {
            int op = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            return op;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar el buffer ante error
            return -1;
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un número entero.");
                scanner.nextLine();
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un valor decimal válido.");
                scanner.nextLine();
            }
        }
    }

    private static boolean leerBoolean(String mensaje) {
        System.out.print(mensaje + " (S/N): ");
        String r = scanner.nextLine().trim().toUpperCase();
        return r.equals("S") || r.equals("SI");
    }

    private static Producto buscarPorCodigo(int codigo) {
        for (Producto c: ListaProductos) {
            if (c.getCodigo() == codigo) return c;
        }
        return null;
    }

    private static boolean existeCodigo(int codigo) {
        if (buscarPorCodigo(codigo) != null) {
            System.out.println(" Error: Ya existe un vuelo registrado con ese código.");
            return true;
        }
        return false;
    }
    
    
    private static void mostrarMenu(){
        System.out.println("\n=========== TIENDA ==========");
    System.out.println("1. Agregar producto electrónico                2. Agregar producto alimento");
    System.out.println("3. Agregar producto ropa                       4. Agregar producto limpieza");
    System.out.println("5. Agregar producto higiene personal           6. Asignar producto obsequio");
    System.out.println("7. Listar todos los productos                  8. Vender producto");
    System.out.println("9. Buscar producto por código                  10. Mostrar productos sin stock");
    System.out.println("11. Calcular valor total del inventario        12. Mostrar productos con obsequio");
    System.out.println("0. Salir");
    System.out.print("¬Ingrese una opción: ");
    }
    
    private static void procesarOpcion(int opcion){
        switch(opcion){
            case 1 -> agregarProductoElectronico();
            case 2 -> agregarProductoAlimento();
            case 3 -> agregarProductoRopa();
            case 4 -> agregarProductoLimpieza();
            case 5 -> agregarProductoHigienePersonal();
            case 6 -> asignarProductoObsequio();
            case 7 -> listaTodosLosProductos();
            case 8 -> venderProducto();
            case 9 -> BuscarProductoPorCodigo();
            case 10 -> mostrarProductosSinStock();
            case 11 -> calcularValorTotalDelInventario();
            case 12 -> mostrarProductosConobsequio();
            case 0 -> {}
            default -> System.out.println(" Opción inválida. Intente nuevamente.");
        }
    }
    
    //mostrar lo del menu
    private static void agregarProductoElectronico(){
        System.out.println("\n------------Registro de producto electronico ---------------");
        int c = leerEntero("Codigo del producto ");
        if(existeCodigo(c))return;
        
        System.out.print("Nombre del producto: ");
        String np= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio ingrese el nombre del prodcuto: ");
            np = scanner.nextLine().trim();
        }
        
        
        double p= leerDouble("Precio del producto: ");
        while (p <= 0) {
            System.out.println(" Precio del producto tiene que ser mayor a 0");
            p = leerEntero("Precio del producto: ");
        }
        
        
        double ct = leerDouble("cantidad del producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        System.out.print("Marca Del Producto ");
        String mc= scanner.nextLine().trim();
        while (mc.isEmpty()) {
            System.out.print(" La marca del producto no puede estar vacio: ");
            mc = scanner.nextLine().trim();
        }
        
        System.out.print("Modelo del producto: ");
        String md= scanner.nextLine().trim();
        while (md.isEmpty()) {
            System.out.print(" Modelo del producto no puede estar vacio: ");
            md = scanner.nextLine().trim();
        }
        
        boolean g = leerBoolean("Tiene garantia?"); 
        
        ListaProductos.add(new ProductoElectronico(c,np,p,ct, mc, md, g));
        System.out.println("Registrado producto electronico ");
        //int codigo, String nombreProducto, double precio, 
        //double cantidad,String marca, String modelo, boolean garantia

    }
    private static void agregarProductoAlimento(){
        //codigo
        System.out.println("\n------------Registro de producto electronico ---------------");
        int c = leerEntero("Codigo del producto ");
        if(existeCodigo(c))return;
        
        //nombreProducto
        System.out.print("Nombre del producto: ");
        String np= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio ingrese el nombre del prodcuto: ");
            np = scanner.nextLine().trim();
        }
        
        //precio
        double p= leerDouble("Precio del producto: ");
        while (p <= 0) {
            System.out.println(" Precio del producto tiene que ser mayor a 0 ");
            p = leerEntero("Precio del producto: ");
        }
        
        //cantidad
        double ct = leerDouble("cantidad del producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        // pesoKg
        double pK = leerDouble("Ingrese el peso en Kg: ");
        while (ct <= 0) {
            System.out.println("Peso por Kg tiene que ser mayor a 0 ");
            ct = leerDouble("cantidad del producto: ");
        }
        
        
        //tieneMarca
        boolean tM = leerBoolean("¿Tiene Marca? ");
        
        //nom_marca
        String nm;
        if (tM) {
            System.out.print("Ingrese el nombre de la marca: ");
            nm = scanner.nextLine().trim();
            while (nm.isEmpty()) {
                System.out.print("La marca no puede estar vacía. Ingrese la marca: ");
                nm = scanner.nextLine().trim();
            }
        }else {
            nm = "SIN MARCA";
        }
        ListaProductos.add(new ProductoAlimento(c, np,p,ct,pK, tM,nm));
        System.out.println("Registrado producto de alimento :D ");
        //int codigo, String nombreProducto, double precio, double cantidad,double pesoKg, boolean tieneMarca, String nom_marca)
    }
    private static void agregarProductoRopa(){
        //codigo
        System.out.println("\n------------Registro de Producto de Ropa---------------");
        int c = leerEntero("Codigo del producto: ");
        if(existeCodigo(c))return;
        
        //nombreProducto
        System.out.print("Nombre del producto: ");
        String np= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio, ingrese el nombre del prodcuto: ");
            np = scanner.nextLine().trim();
        }
        
        //precio
        double p= leerDouble("Precio del producto: ");
        while (p <= 0) {
            System.out.println(" Precio del producto tiene que ser mayor a 0 ");
            p = leerEntero("Precio del producto: ");
        }
        
        //cantidad
        double ct = leerDouble("cantidad del producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        // talla
        System.out.print("Ingrese la talla de la ropa: ");
        String t= scanner.nextLine().trim();
        while (t.isEmpty()) {
            System.out.print("La talla de la ropa no puede quedar vacio, ingrese la talla de la ropa:  ");
            t = scanner.nextLine().trim();
        }
        
        //color
        System.out.print("Ingrese el color de la ropa: ");
        String cl= scanner.nextLine().trim();
        while (cl.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio ingrese el nombre del prodcuto: ");
            cl = scanner.nextLine().trim();
        }
        
        // tiene_marca?
        boolean tM = leerBoolean("¿Tiene Marca? ");
        
        //nom_marca
        String nm;
        if (tM) {
            System.out.print("Ingrese el nombre de la marca: ");
            nm = scanner.nextLine().trim();
            while (nm.isEmpty()) {
                System.out.print("La marca no puede estar vacía. Ingrese la marca: ");
                nm = scanner.nextLine().trim();
            }
        }else {
            nm = "SIN MARCA";
        }
        ListaProductos.add(new ProductoRopa(c, np,p,ct,t, cl,tM,nm));
        System.out.print("Registrado producto de ropa :D ");
//ProductoRopa(int codigo, String nombreProducto, double precio, double cantidad,String talla, String color
//, boolean tieneMarca, String nomMarca)
    }
    private static void agregarProductoLimpieza(){
        //codigo
        System.out.println("\n------------Registro de Producto de Ropa---------------");
        int c = leerEntero("Codigo del producto: ");
        if(existeCodigo(c))return;
        
        //nombreProducto
        System.out.print("Nombre del producto: ");
        String np= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio, ingrese el nombre del prodcuto: ");
            np = scanner.nextLine().trim();
        }
        
        //precio
        double p= leerDouble("Precio del producto: ");
        while (p <= 0) {
            System.out.println(" Precio del producto tiene que ser mayor a 0 ");
            p = leerEntero("Precio del producto: ");
        }
        
        //cantidad
        double ct = leerDouble("cantidad del producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        //marca
        System.out.print("Ingrese la marca del prodcuto: ");
        String m= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print("La marca del producto no puede quedar vacio,ingrese la marca del producto ");
            np = scanner.nextLine().trim();
        }
        
        //cantidadContenido
        double cC= leerDouble("Ingrese la cantidad que tiene el producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        //unidadMedida
        System.out.print("Ingrese la unidad de medida del prodcuto(Undad/Litro): ");
        String uM= scanner.nextLine().trim();
        while (uM.isEmpty()) {
            System.out.print("La unidad de medida del producto no puede estar vacio, Ingrese la cantidad del producto ");
            uM = scanner.nextLine().trim();
        }
        
        ListaProductos.add(new ProductoLimpieza(c, np, p,ct, m,cC,uM));
        System.out.print("Registro de Producto de limpieza registradamente :D");
        //public ProductoLimpieza(int codigo, String nombreProducto, double precio, 
        //double cantidad,   String marca, double cantidadContenido, String unidadMedida)
    }
    private static void agregarProductoHigienePersonal(){
        //codigo
        System.out.println("\n------------Registro de Producto de Ropa---------------");
        int c = leerEntero("Codigo del producto: ");
        if(existeCodigo(c))return;
        
        //nombreProducto
        System.out.print("Nombre del producto: ");
        String np= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print(" El nombre del producto no puede estar vacio, ingrese el nombre del prodcuto: ");
            np = scanner.nextLine().trim();
        }
        
        //precio
        double p= leerDouble("Precio del producto: ");
        while (p <= 0) {
            System.out.println(" Precio del producto tiene que ser mayor a 0 ");
            p = leerEntero("Precio del producto: ");
        }
        
        //cantidad
        double ct = leerDouble("cantidad del producto: ");
        while (ct <= 0) {
            System.out.println(" cantidad del producto tiene que ser mayor a 0");
            ct = leerDouble("cantidad del producto: ");
        }
        
        //marca
        System.out.print("Ingrese la marca del prodcuto: ");
        String m= scanner.nextLine().trim();
        while (np.isEmpty()) {
            System.out.print("La marca del producto no puede quedar vacio,ingrese la marca del producto ");
            np = scanner.nextLine().trim();
        }
        
        //Fragancia
        System.out.print("Ingrese la fragancia del prodcuto: ");
        String f= scanner.nextLine().trim();
        while (f.isEmpty()) {
            System.out.print("EL ingreso de fragancia de producto no puede estar vacio, ingresa la fragancia del producto: ");
            f = scanner.nextLine().trim();
        }
        
        //cantidadContenido
        double cC = leerDouble("Ingrese la cantidad del producto: ");
        while (cC <= 0) {
            System.out.println("Cantidad del producto tiene que ser mayor a 0");
            cC = leerDouble("cantidad del producto: ");
        }
        
        //unidadMedida
        System.out.print("Ingrese la unidad de medida del prodcuto: ");
        String uM = scanner.nextLine().trim();
        while (uM.isEmpty()) {
            System.out.print("La unidad de medida del producto no puede estar vacio, ingrese la unidad de medida del producto: ");
            uM = scanner.nextLine().trim();
        }
        ListaProductos.add(new ProductoHigienePersonal(c, np, p,ct,m,f,cC,uM));
        System.out.print("Registrado exitosamente el producto de higiene personal :D");
        //public ProductoHigienePersonal( int codigo, String nombreProducto, double precio, double cantidad, 
        //String marca, String fragancia, double cantidadContenido, String unidadMedida)
    }
    private static void asignarProductoObsequio(){
        System.out.print("\n--- Asignar Producto Obsequio (RELACIÓN REFLEXIVA) ---");
        int cod1 = leerEntero("Ingrese el codigo del productob inicial (Origen): ");
        Producto productoOrigen = buscarPorCodigo(cod1);
        
        int cod2 = leerEntero("Ingrese el codigo del producto premio ");
        Producto productoObsequio = buscarPorCodigo(cod2);
        
        if (productoOrigen == null || productoObsequio == null) {
            System.out.println(" Error: Uno o ambos códigos de porducto no existen.");
            return;
        }
        if (cod1 == cod2) {
            System.out.println(" Error: Un producto no puede ser escala de sí mismo.");
            return;
        }
        
        // Establecer la relación reflexiva unidireccional
        productoOrigen.setProductoObsequio(productoObsequio);
        System.out.printf(" ¡Éxito! El producto %d su producto obsequio es %d.%n", cod1, cod2);
    }
    //Lista de los productos
    private static void listaTodosLosProductos() {
    if (ListaProductos.isEmpty()) {
        System.out.println("\nNo hay productos registrados.");
        return;
    }

    imprimirCabeceraProductos();

    for (Producto p : ListaProductos) {
        p.mostrarInformacion();
    }

    imprimirPieProductos();
    }
    private static void imprimirCabeceraProductos() {
    System.out.println("=================================================================================================");
    System.out.printf("%-6s | %-22s | %-14s | %-10s | %-8s | %-12s | %-10s%n",
            "CODIGO", "NOMBRE", "TIPO", "PRECIO", "CANT.", "ESTADO", "OBSEQUIO");
    System.out.println("=================================================================================================");
    }
    private static void imprimirPieProductos() {
    System.out.println("=================================================================================================");
}
    //venta del producto
    private static void venderProducto() {
        System.out.println("\n--- VENDER PRODUCTO ---");
        int codigo = leerEntero("Ingrese código del producto: ");
        Producto producto = buscarPorCodigo(codigo);
        
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        double cantidadVenta = leerDouble("Cantidad a vender: ");
        if (cantidadVenta <= 0) {
            System.out.println("Cantidad inválida.");
            return;
        }
        if (cantidadVenta > producto.getCantidad()) {
            System.out.println("Stock insuficiente.");
            return;
        }
        producto.setCantidad(producto.getCantidad() - cantidadVenta);
        if (producto.getCantidad() == 0) {
            producto.setEstado("SIN_STOCK");
    }
        
        System.out.println("Venta realizada correctamente.");
        // Verificar obsequio
        if (producto.getProductoObsequio() != null) {
            Producto regalo = producto.getProductoObsequio();
            if (regalo.getCantidad() > 0) {
                regalo.setCantidad(regalo.getCantidad() - cantidadVenta);
                if (regalo.getCantidad() <= 0) {
                    regalo.setCantidad(0);
                    regalo.setEstado("SIN_STOCK");
                }
                
                System.out.println(
                        "Se entregó el producto obsequio: "
                                + regalo.getNombreProducto());
            }
        }
    }
    //buscar producto
    private static void BuscarProductoPorCodigo() {
        int codigo = leerEntero("\nIngrese código del producto: ");
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            System.out.println("No se encontró ningún producto con código: " + codigo);
            return;
        }
        System.out.println("\n=========== PRODUCTO ENCONTRADO ===========");
        imprimirCabeceraProductos();
        producto.mostrarInformacion();
        imprimirPieProductos();
    }
    private static void mostrarProductosSinStock() {
        boolean encontrado = false;
        System.out.println("\n=================== PRODUCTOS SIN STOCK ===================");
        imprimirCabeceraProductos();
        for (Producto p : ListaProductos) {
            if (p.getCantidad() == 0 || p.getEstado().equalsIgnoreCase("SIN_STOCK")) {
                p.mostrarInformacion();
                encontrado = true;
            }
        }
        imprimirPieProductos();
        if (!encontrado) {
            System.out.println("No existen productos sin stock.");
        }
    }
    //valor del inventario 
    private static void calcularValorTotalDelInventario() {
        double total = 0;
        System.out.println("\n=============== VALOR DEL INVENTARIO ===============");
        for (Producto p : ListaProductos) {
            double subtotal = p.precioFinal() * p.getCantidad();
            System.out.printf("%-20s | Cantidad: %-6.2f | Subtotal: S/ %.2f%n",
            p.getNombreProducto(),p.getCantidad(),subtotal);
            total += subtotal;
        }
        System.out.println("----------------------------------------------------");
        System.out.printf("TOTAL INVENTARIO: S/ %.2f%n", total);
    }
    //Producto Con Obsequio
    private static void mostrarProductosConobsequio() {
        boolean encontrado = false;
        System.out.println("\n=============== PRODUCTOS CON OBSEQUIO ===============");
        imprimirCabeceraProductos();
        for (Producto p : ListaProductos) {
            if (p.getProductoObsequio() != null) {
                p.mostrarInformacion();
                encontrado = true;
            }
        }imprimirPieProductos();
        if (!encontrado) {
            System.out.println("No existen productos con obsequio asignado.");
        }
    }

}
