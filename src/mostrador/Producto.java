/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public abstract class Producto {
    private int codigo;
    private String nombreProducto;
    private double precio;
    private double cantidad;
    private String estado;
    
    private Producto productoObsequio;

    public Producto(int codigo, String nombreProducto, double precio, double cantidad) {
        setCodigo(codigo);
        setNombreProducto(nombreProducto);
        setPrecio(precio);
        setCantidad(cantidad);
        this.estado = "EN_STOCK";
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("El código debe ser mayor a 0");
        }
        this.codigo = codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombreProducto = nombreProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("Precio tiene que ser mayor de 0");
        }this.precio = precio;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad tiene q ser mayor a 0");
        }this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!estado.equals("EN_STOCK") && !estado.equals("SIN_STOCK")) {
            throw new IllegalArgumentException("ESTADO Invalido");
        }
        this.estado = estado;
    }

    public Producto getProductoObsequio() {
        return productoObsequio;
    }

    public void setProductoObsequio(Producto productoObsequio) {
        this.productoObsequio = productoObsequio;
    }
    
    public abstract double precioFinal();

    public abstract String getTipoProducto();

    public abstract void mostrarInformacion();
    
    

}
