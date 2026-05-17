package tallers6;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Ventana {
    private JPanel Ventana;
    private JTextField txtID;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JComboBox cmbMes;
    private JTextField txtVentaMensual;
    private JButton btnRegistrar;
    private JButton btnBusquedaBinaria;
    private JButton btnBusquedaLineal;
    private JButton btnBusquedaCadenas;
    private JButton btnActualizarPrecio;
    private JTextArea textArea1;

    private Tienda tienda;

    public Ventana() {
        tienda = new Tienda();

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtID.getText());
                    String nombre = txtNombre.getText();
                    double precio = Double.parseDouble(txtPrecio.getText());
                    String mes = cmbMes.getSelectedItem().toString();
                    double ventaMensual = Double.parseDouble(txtVentaMensual.getText());

                    tienda.registrarVenta(id, nombre, precio, mes, ventaMensual);
                    JOptionPane.showMessageDialog(null, "Venta registrada correctamente");
                    textArea1.setText(tienda.toString());
                    setear();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al registrar venta: " + ex.getMessage());
                }
            }
        });

        btnBusquedaBinaria.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtID.getText());
                    List<Venta> resultados = tienda.buscarPorIdBinaria(id);
                    mostrarResultados(resultados);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        btnBusquedaLineal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nombre = txtNombre.getText();
                    List<Venta> resultados = tienda.buscarPorNombreLineal(nombre);
                    mostrarResultados(resultados);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        btnBusquedaCadenas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String subcadena = txtNombre.getText();
                List<Venta> resultados = tienda.buscarPorCadena(subcadena);
                if (resultados.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No se encontraron coincidencias");
                } else {
                    mostrarResultados(resultados);
                }
            }
        });

        btnActualizarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String idTexto = txtID.getText();
                    String nombre = txtNombre.getText();
                    double nuevoPrecio = Double.parseDouble(txtPrecio.getText());

                    Producto productoActualizado = null;

                    if (!idTexto.isEmpty()) {
                        int id = Integer.parseInt(idTexto);
                        productoActualizado = tienda.actualizarPrecioPorId(id, nuevoPrecio);
                        JOptionPane.showMessageDialog(null, "Precio actualizado correctamente (por ID)");
                    } else if (!nombre.isEmpty()) {
                        productoActualizado = tienda.actualizarPrecioPorNombre(nombre, nuevoPrecio);
                        JOptionPane.showMessageDialog(null, "Precio actualizado correctamente (por nombre)");
                    } else {
                        JOptionPane.showMessageDialog(null, "Debe ingresar ID o nombre para actualizar el precio");
                    }

                    if (productoActualizado != null) {
                        textArea1.setText(productoActualizado.toString());
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
    }

    private void mostrarResultados(List<Venta> resultados) {
        textArea1.setText("");
        for (Venta v : resultados) {
            textArea1.append(v.toString() + "\n----------------------\n");
        }
    }

    private void setear() {
        txtID.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtVentaMensual.setText("");
        cmbMes.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Gestión de Ventas Mensuales");
        frame.setContentPane(new Ventana().Ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
