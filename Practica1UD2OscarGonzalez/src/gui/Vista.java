package gui;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;

public class Vista {

    JTabbedPane tabbedPane1;
    JPanel panel1;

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
    private JLabel lblSegunda;
    private JTextField txtSegunda;


}
