package tallers6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tienda {
    private List<Venta> ventas;
    private List<Producto> productos;

    public Tienda() {
        ventas = new ArrayList<>();
        productos = new ArrayList<>();
    }

    // Registrar nueva venta
    public void registrarVenta(int idProducto, String nombreProducto, double precio, String mes, double ventaMensual) throws Exception {
        Producto producto = buscarProductoPorId(idProducto);
        if (producto == null) {
            producto = new Producto(idProducto, nombreProducto, precio);
            productos.add(producto);
        }
        ventas.add(new Venta(producto, mes, ventaMensual));
    }

    // Buscar por ID (binaria)
    public List<Venta> buscarPorIdBinaria(int idProducto) throws Exception {
        Collections.sort(ventas);
        List<Venta> resultados = new ArrayList<>();
        int inicio = 0;
        int fin = ventas.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Venta v = ventas.get(medio);
            if (v.getProducto().getIdProducto() == idProducto) {
                for (Venta venta : ventas) {
                    if (venta.getProducto().getIdProducto() == idProducto) {
                        resultados.add(venta);
                    }
                }
                return resultados;
            } else if (v.getProducto().getIdProducto() < idProducto) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        throw new Exception("No se encuentra ID: " + idProducto);
    }

    // Buscar por nombre (lineal)
    public List<Venta> buscarPorNombreLineal(String nombreProducto) throws Exception {
        List<Venta> resultados = new ArrayList<>();
        for (Venta v : ventas) {
            if (v.getProducto().getNombreProducto().equalsIgnoreCase(nombreProducto)) {
                resultados.add(v);
            }
        }
        if (resultados.isEmpty()) {
            throw new Exception("No se encuentra producto: " + nombreProducto);
        }
        return resultados;
    }

    // Buscar por subcadena (cadenas)
    public List<Venta> buscarPorCadena(String subcadena) {
        List<Venta> resultados = new ArrayList<>();
        for (Venta v : ventas) {
            if (v.getProducto().getNombreProducto().toLowerCase().contains(subcadena.toLowerCase())) {
                resultados.add(v);
            }
        }
        return resultados;
    }

    // Actualizar precio por ID
    public Producto actualizarPrecioPorId(int idProducto, double nuevoPrecio) throws Exception {
        Producto producto = buscarProductoPorId(idProducto);
        if (producto != null) {
            producto.setPrecio(nuevoPrecio);
            return producto;
        } else {
            throw new Exception("No se encuentra ID: " + idProducto);
        }
    }

    // Actualizar precio por nombre
    public Producto actualizarPrecioPorNombre(String nombreProducto, double nuevoPrecio) throws Exception {
        Producto producto = buscarProductoPorNombre(nombreProducto);
        if (producto != null) {
            producto.setPrecio(nuevoPrecio);
            return producto;
        } else {
            throw new Exception("No se encuentra producto: " + nombreProducto);
        }
    }

    // Métodos auxiliares
    private Producto buscarProductoPorId(int idProducto) {
        for (Producto p : productos) {
            if (p.getIdProducto() == idProducto) {
                return p;
            }
        }
        return null;
    }

    private Producto buscarProductoPorNombre(String nombreProducto) {
        for (Producto p : productos) {
            if (p.getNombreProducto().equalsIgnoreCase(nombreProducto)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Venta v : ventas) {
            sb.append(v.toString()).append("\n----------------------\n");
        }
        return sb.toString();
    }
}
