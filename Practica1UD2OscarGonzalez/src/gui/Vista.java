package gui;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {

    JTabbedPane tabbedPane1;
    JPanel panel1;
    private final static String TITULO_FRAME = "Aplicacion tienda productos fotograficos";

    //PANEL PRODUCTOS
    JPanel JPanelProductos;

    JRadioButton radioBtnAccesorio;
    JRadioButton radioBtnCamara;
    JRadioButton radioBtnIluminacion;
    JRadioButton radioBtnObjetivo;

    JLabel lblNombreProducto;
    JTextField txtNombreProducto;

    JLabel lblMarca;
    JTextField txtMarca;

    JLabel lblFechaCreacion;
    DatePicker dpFechaCreacionProducto;

    JLabel lblPrecio;
    JTextField txtPrecio;

    JLabel lblStock;
    JSpinner spnStock;

    JLabel lblPrimera;
    JTextField txtPrimera;

    JLabel lblTecera;
    JTextField txtTercera;

    JLabel lblCuarta;
    JTextField txtCuarta;

    JButton btnCrearNuevoProducto;
    JButton btnLimpiarProducto;

    JComboBox cmbFiltroBuscar;
    JTextField txtBuscarProducto;
    JButton btnBuscarProducto;

    JTable tablaProductos;
    JButton btnModificarProducto;
    JButton btnEliminarProducto;

    //PANEL CLIENTES
    JPanel JPanelClientes;

    JLabel lblFichaDelCliente;

    JLabel lblDNI;
    JTextField txtDNI;

    JLabel lblNombreCliente;
    JTextField txtNombreCliente;

    JLabel lblApellidosCliente;
    JTextField txtApellidosCliente;

    JLabel lblEmail;
    JTextField txtEmail;

    JLabel lblTelefono;
    JTextField txtTelefono;

    JLabel lblDireccion;
    JTextField txtDireccion;

    JLabel lblCiudad;
    JTextField txtCiudad;

    JLabel lblCP;
    JTextField txtCP;

    JButton btnCrearNuevoCliente;
    JButton btnLimpiarCliente;

    JTextField txtBuscarCliente;
    JButton btnBuscarCliente;
    JButton btnModificarCliente;
    JButton btnEliminarCliente;

    JTable tablaClientes;

    //PANEL NUEVA VENTA
    JPanel JPanelNuevaVenta;

    JLabel lblCliente;
    JComboBox cmbClientes;

    JLabel lblFechaVenta;
    DatePicker dpFechaVenta;

    JLabel lblMetodoPago;
    JComboBox cmbMetodoPago;

    JLabel lblProducto;
    JComboBox cmbProductos;

    JLabel lblCantidad;
    JSpinner spnCantidad;

    JButton btnAnadirVenta;

    JTable tablaNuevaVenta;

    JButton btnEliminarVenta;

    JPanel panelResumenVenta;
        JLabel lblResumen;
        JLabel lblBaseImponible;
            JLabel lblResultadoBaseImponible;
        JLabel lblIVA;
            JLabel lblResultadoIVA;
        JLabel lblTotal;
        JLabel lblResultadoTotal;
        JButton btnConfirmarVenta;

    //PANEL PEDIDOS
    JPanel JPanelPedidos;

    JComboBox cmbFiltroPedidos;

    JTextField txtBuscarClienteFecha;
    JButton btnBuscarPedido;

    JTable tablaBuscarPedido;

    JLabel lblResumenPedido;
    JTable tablaResumenPedido;


    JButton btnMarcarEnviado;
    JButton btnCancelarPedido;
    JLabel lblSegunda;
    JTextField txtSegunda;

    //menubar
    JMenuItem itemOpciones;
    JMenuItem itemDesconectar;
    JMenuItem itemSalir;
    OptionDialog optionDialog;

    //Cargar el cuadro dialogo
    JDialog adminPasswordDialog;
    JButton btnValidate;
    JPasswordField adminPassword;

    //Constructor de vista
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
        this.setLocationRelativeTo(null);
        optionDialog = new OptionDialog(this);

        //datos que queremos que se carguen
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
        barra.add(Box.createHorizontalGlue()); //Crear la cajita con aspecto centrado
        this.setJMenuBar(barra);

    }




}
