package gui;

import base.enums.Disponibilidad;
import base.enums.GenerosVideojuegos;
import base.enums.MetodoPago;
import base.enums.Plataformas;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DateTimePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame {
    JTabbedPane tabbedPane1;
    JPanel panel1;
    private final static String TITULO_FRAME = "Aplicación videojuegos";

    //videojuegos
    JPanel JPanelVideojuegos;
    JTextField txtTitulo;
    JComboBox comboGenero;
    JComboBox comboPlataforma;
    JTextField txtPrecio;
    JComboBox comboDisponibilidad;
    DatePicker fechaLanzamiento;
    JButton btnVideojuegosAnadir;
    JButton btnVideojuegosModificar;
    JButton btnVideojuegosEliminar;
    JTable videojuegosTabla;

    //clientes
    JPanel JPanelClientes;
    JTextField txtNombre;
    JTextField txtApellidos;
    JTextField txtTelefono;
    JTextField txtCorreo;
    JButton btnClientesAnadir;
    JButton btnClientesModificar;
    JButton btnClientesEliminar;
    JTable clientesTabla;

    //ventas
    JPanel JPanelVentas;
    JTextField txtCantidad;
    JTextField txtTotal;
    DateTimePicker fechaVenta;
    JButton btnVentasAnadir;
    JButton btnVentasModificar;
    JButton btnVentasEliminar;
    JTable ventasTabla;

    //busqueda
    JLabel etiquetaEstado;
    private JComboBox comboVentaCliente;
    private JComboBox comboVentaVideojuego;
    private JComboBox comboMetodoPago;

    //default table model
    DefaultTableModel dtmVideojuegos;
    DefaultTableModel dtmClientes;
    DefaultTableModel dtmVentas;

    //menubar
    JMenuItem itemOpciones;
    JMenuItem itemDesconectar;
    JMenuItem itemSalir;
    OptionDialog optionDialog;

    //cuadro dialogo
    JDialog adminPasswordDialog;
    JButton btnValidate;
    JPasswordField adminPassword;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    public void initFrame() {
        this.setContentPane(panel1);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.pack();
        this.setVisible(true);
        //modificamos tamaño
        this.setSize(new Dimension(this.getWidth() + 200, this.getHeight()));
        //para que salga en el centro de la pantalla
        this.setLocationRelativeTo(null);
        optionDialog = new OptionDialog(this);
        setMenu();
        setAdminDialog();
        setEnumComboBox();
        setTableModels();
    }

    private void setMenu() {
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Archivo");

        itemOpciones = new JMenuItem("Opciones");
        itemOpciones.setActionCommand("Opciones");

        itemDesconectar = new JMenuItem("Desconectar");
        itemDesconectar.setActionCommand("Desconectar");

        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");

        menu.add(itemOpciones);
        menu.add(itemDesconectar);
        menu.add(itemSalir);

        barra.add(menu);
        barra.add(Box.createHorizontalGlue());
        this.setJMenuBar(barra);
    }

    private  void setAdminDialog() {
        btnValidate = new JButton("Validar");
        btnValidate.setActionCommand("abrirOpciones");

        adminPassword = new JPasswordField();
        adminPassword.setPreferredSize(new Dimension(100, 26));
        Object[] options = new Object[] {adminPassword, btnValidate}; //vector con boton y contraseña
        JOptionPane jop = new JOptionPane("Introduce la contraseña",
                JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION, null, options);
        adminPasswordDialog = new JDialog(this, "Opciones", true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop); //contenedor
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this); //lo pongo en este cuadro de dialogo
    }

    private void setEnumComboBox() {
        for (Disponibilidad constant : Disponibilidad.values()) {
            comboDisponibilidad.addItem(constant.getValor());
        }
        comboDisponibilidad.setSelectedIndex(-1);

        for (GenerosVideojuegos constant : GenerosVideojuegos.values()) {
            comboGenero.addItem(constant.getValor());
        }
        comboGenero.setSelectedIndex(-1);

        for (Plataformas constant : Plataformas.values()) {
            comboPlataforma.addItem(constant.getValor());
        }
        comboPlataforma.setSelectedIndex(-1);

        for (MetodoPago constant : MetodoPago.values()) {
            comboMetodoPago.addItem(constant.getValor());
        }
        comboMetodoPago.setSelectedIndex(-1);
    }

    private void setTableModels() {
        //videojuegos
        this.dtmVideojuegos = new DefaultTableModel();
        this.videojuegosTabla.setModel(dtmVideojuegos);
        //clientes
        this.dtmClientes = new DefaultTableModel();
        this.clientesTabla.setModel(dtmClientes);
        //ventas
        this.dtmVentas = new DefaultTableModel();
        this.ventasTabla.setModel(dtmVentas);
    }
}
