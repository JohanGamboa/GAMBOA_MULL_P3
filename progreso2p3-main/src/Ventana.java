import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JTextField txtPrecio;
    private JSpinner spiCantidad;
    private JSpinner spiId;
    private JTextField txtNombre;
    private JComboBox cboCategoria;
    private JButton btnRegistrar;
    private JButton btnEditar;
    private JList lstRegistrar;
    private JTextField txtBuNombre;
    private JComboBox cboBuCategoria;
    private JButton btnOdrenarPrecio;
    private JButton btnNombre;
    private JList lstBuscar;
    private JButton btnBuscarporID;
    InventarioProductos tienda = new InventarioProductos();
//Escriba los nombres de los Autores
    //Autor1: Gamboa Johan
    //Autor2: Mullo Emily

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void llenarLista(){
        DefaultListModel dlm = new DefaultListModel<>();
        for(Producto p:tienda.getLista()){
            dlm.addElement(p);
        }
        lstRegistrar.setModel(dlm);
    }

    public void llenarLista1(){
        DefaultListModel dlm = new DefaultListModel<>();
        for(Producto p:tienda.getLista()){
            dlm.addElement(p);
        }
        lstBuscar.setModel(dlm);
    }

    public Ventana() {
        llenarLista();
        llenarLista1();
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int) spiId.getValue();
                String nombre = txtNombre.getText();
                String categoria = cboCategoria.getSelectedItem().toString();
                int cantidad = (int) spiCantidad.getValue();
                float precio = Float.parseFloat(txtPrecio.getText());

                Producto p = new Producto(id, nombre, categoria, cantidad, precio);

                tienda.agregar(id, p);
                llenarLista();
                llenarLista1();
                JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
            }
        });
        btnBuscarporID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int) spiId.getValue();
                int indice = tienda.buscarId(id);
                System.out.println(indice);
                txtNombre.setText(tienda.getLista().get(indice).getNombre());
                cboCategoria.setSelectedItem(tienda.getLista().get(indice).getCategoria());
                spiCantidad.setValue(tienda.getLista().get(indice).getCantidad());
                txtPrecio.setText(String.valueOf(tienda.getLista().get(indice).getPrecio()));
            }
        });
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int) spiId.getValue();
                String nombre = txtNombre.getText();
                String categoria = cboCategoria.getSelectedItem().toString();
                int cantidad = (int) spiCantidad.getValue();
                float precio = Float.parseFloat(txtPrecio.getText());

                Producto p = new Producto(id, nombre, categoria, cantidad, precio);
                tienda.editar(id, p);
                llenarLista();
                llenarLista1();

            }
        });
        btnNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtBuNombre.getText();
                DefaultListModel dlm = new DefaultListModel<>();

                int indice = tienda.buscarNombre(nombre);
                if(!nombre.isEmpty() && indice != -1){

                    dlm.addElement(tienda.getLista().get(indice));

                }

                if(nombre.isEmpty()){
                    for(Producto p:tienda.getLista()){
                        dlm.addElement(p);
                    }
                }
                lstBuscar.setModel(dlm);
            }
        });
        btnOdrenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = cboBuCategoria.getSelectedItem().toString().trim();
                DefaultListModel dlm = new DefaultListModel<>();
                tienda.ordenarPrecio();
                for(Producto p:tienda.getLista()){
                    if(p.getCategoria().equals(categoria)){
                        dlm.addElement(p);
                    }
                }
                lstBuscar.setModel(dlm);

            }
        });
    }
}
