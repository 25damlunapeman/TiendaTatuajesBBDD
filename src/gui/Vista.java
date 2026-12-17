package gui;

import base.enums.EspecialidadEmpleados;
import base.enums.EstiloTatuajes;
import base.enums.TipoServicios;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DateTimePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame {
    JTabbedPane tabbedPane1;
    JPanel panel1;
    private final static String TITULO_FRAME = "Aplicacion tienda tatuajes";

    //clientes
    JPanel JPanelCliente;
    JTextField txtNombreCliente;
    JTextField txtApellidosCliente;
    JTextField txtTelefonoCliente;
    JTextField txtEmailCliente;
    DatePicker fechaNacimiento;
    JButton btnAnadirCliente;
    JButton btnModificarCliente;
    JButton btnEliminarCliente;
    JTable clienteTabla;

    //empleados
    JPanel JPanelEmpleado;
    JTextField txtNombreEmpleado;
    JTextField txtApellidosEmpleado;
    JComboBox comboEspecialidad;
    JTextField txtTelefonoEmpleado;
    JTextField txtEmailEmpleado;
    DatePicker fechaContratacion;
    JButton btnAnadirEmpleado;
    JButton btnModificarEmpleado;
    JButton btnEliminarEmpleado;
    JTable empleadoTabla;

    //servicios
    JPanel JPanelServicio;
    JComboBox comboCliente;
    JComboBox comboEmpleado;
    JComboBox comboServicio;
    JComboBox comboEstilo;
    JTextField txtPrecio;
    DateTimePicker fechaCita;
    JButton btnAnadirServicio;
    JButton btnModificarServicio;
    JButton btnEliminarServico;
    JTable servicioTabla;

    //busqueda
    JLabel etiquetaEstado;

    //default table model
    DefaultTableModel dtmClientes;
    DefaultTableModel dtmEmpleados;
    DefaultTableModel dtmServicios;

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

    private void setEnumComboBox() {
        for (EspecialidadEmpleados constant : EspecialidadEmpleados.values()) {
            comboEspecialidad.addItem(constant.getValor());
        }
        comboEspecialidad.setSelectedIndex(-1);
        for (EstiloTatuajes constant : EstiloTatuajes.values()) {
            comboEstilo.addItem(constant.getValor());
        }
        comboEstilo.setSelectedIndex(-1);

        for (TipoServicios constant : TipoServicios.values()) {
            comboServicio.addItem(constant.getValor());
        }
        comboServicio.setSelectedIndex(-1);
    }
    private void setTableModels() {
        this.dtmClientes = new DefaultTableModel();
        this.clienteTabla.setModel(dtmClientes);
        this.dtmEmpleados = new DefaultTableModel();
        this.empleadoTabla.setModel(dtmEmpleados);
        this.dtmServicios = new DefaultTableModel();
        this.servicioTabla.setModel(dtmServicios);
    }

    private void setAdminDialog() {
        btnValidate = new JButton("Validar");
        btnValidate.setActionCommand("abrirOpciones");
        adminPassword = new JPasswordField();
        adminPassword.setPreferredSize(new Dimension(100, 26));
        Object[] options = new Object[]{adminPassword, btnValidate}; //creo vector con boton y contraseña
        JOptionPane jop = new JOptionPane("Introduce la contraseña",
                JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION, null, options);
        adminPasswordDialog = new JDialog(this, "Opciones", true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop); //contenedor
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this); //lo pongo en este cuadro de dialogo
    }
}
