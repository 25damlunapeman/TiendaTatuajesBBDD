package gui;

import util.Util;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Vector;

public class Controlador implements ActionListener, ListSelectionListener, WindowListener{
    private Modelo modelo;
    private Vista vista;
    boolean refrescar;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        modelo.conectar();
        setOptions();
        addActionListeners(this);
        addWindowSelectionListener(this);
        refrescarTodo();
        iniciar();
    }

    private void addActionListeners(ActionListener listener){
        vista.btnValidate.addActionListener(listener);
        vista.btnAnadirCliente.addActionListener(listener);
        vista.btnAnadirEmpleado.addActionListener(listener);
        vista.btnAnadirServicio.addActionListener(listener);
        vista.btnEliminarCliente.addActionListener(listener);
        vista.btnEliminarEmpleado.addActionListener(listener);
        vista.btnEliminarServico.addActionListener(listener);
        vista.btnModificarCliente.addActionListener(listener);
        vista.btnModificarEmpleado.addActionListener(listener);
        vista.btnModificarServicio.addActionListener(listener);
        vista.optionDialog.btnOpcionesGuardar.addActionListener(listener);
        vista.itemOpciones.addActionListener(listener);
        vista.itemDesconectar.addActionListener(listener);
        vista.itemSalir.addActionListener(listener);


    }

    private void addWindowSelectionListener(WindowListener listener){
        vista.addWindowListener(listener);
    }

    private void setOptions() {
        vista.optionDialog.txtIP.setText(modelo.getIp());
        vista.optionDialog.txtUsuario.setText(modelo.getUser());
        vista.optionDialog.pfPass.setText(modelo.getPassword());
        vista.optionDialog.pfAdmin.setText(modelo.getAdminPassword());
    }

    private void borrarCamposCliente(){
        vista.txtNombreCliente.setText("");
        vista.txtApellidosCliente.setText("");
        vista.txtTelefonoCliente.setText("");
        vista.txtEmailCliente.setText("");
        vista.fechaNacimiento.setText("");
    }
    private void borrarCamposEmpleado(){
        vista.txtNombreEmpleado.setText("");
        vista.txtApellidosEmpleado.setText("");
        vista.comboEspecialidad.setSelectedIndex(-1);
        vista.txtTelefonoEmpleado.setText("");
        vista.txtEmailEmpleado.setText("");
        vista.fechaContratacion.setText("");
    }
    private void borrarCamposServicio(){
        vista.comboCliente.setSelectedIndex(-1);
        vista.comboEmpleado.setSelectedIndex(-1);
        vista.comboServicio.setSelectedIndex(-1);
        vista.comboEstilo.setSelectedIndex(-1);
        vista.txtPrecio.setText("");
        vista.fechaCita.setText("");
    }

    private boolean comprobarClienteVacio(){
        return vista.txtNombreCliente.getText().isEmpty() ||
        vista.txtApellidosCliente.getText().isEmpty() ||
        vista.txtTelefonoCliente.getText().isEmpty()||
        vista.txtEmailCliente.getText().isEmpty()||
        vista.fechaNacimiento.getText().isEmpty();
    }
    private boolean comprobarEmpleadoVacio(){
        return vista.txtNombreEmpleado.getText().isEmpty() ||
        vista.txtApellidosEmpleado.getText().isEmpty() ||
        vista.comboEspecialidad.getSelectedIndex() == -1 ||
        vista.txtTelefonoEmpleado.getText().isEmpty() ||
        vista.txtEmailEmpleado.getText().isEmpty() ||
        vista.fechaContratacion.getText().isEmpty();
    }
    private boolean comprobarServicioVacio(){
        return vista.comboCliente.getSelectedIndex() ==-1 ||
        vista.comboEmpleado.getSelectedIndex() == -1 ||
        vista.comboServicio.getSelectedIndex() == -1 ||
        vista.comboEstilo.getSelectedIndex() == -1 ||
        vista.txtPrecio.getText().isEmpty() ||
        vista.fechaCita.getText().isEmpty();
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting() && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
            if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                int row = vista.clienteTabla.getSelectedRow();
                vista.txtNombreCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,1)));
                vista.txtApellidosCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,2)));
                vista.txtTelefonoCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,3)));
                vista.txtEmailCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,4)));
                vista.fechaNacimiento.setDate((Date.valueOf(String.valueOf(vista.clienteTabla.getValueAt(row,5)))).toLocalDate());
            } else if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                int row = vista.empleadoTabla.getSelectedRow();
                vista.txtNombreEmpleado.setText(String.valueOf(vista.clienteTabla.getValueAt(row,1)));
                vista.txtApellidosEmpleado.setText(String.valueOf(vista.clienteTabla.getValueAt(row,2)));
                vista.txtTelefonoEmpleado.setText(String.valueOf(vista.clienteTabla.getValueAt(row,3)));
                vista.txtEmailEmpleado.setText(String.valueOf(vista.clienteTabla.getValueAt(row,4)));
                vista.comboEspecialidad.setSelectedItem(String.valueOf(vista.empleadoTabla.getValueAt(row,5)));
                vista.fechaContratacion.setDate((Date.valueOf(String.valueOf(vista.clienteTabla.getValueAt(row,6)))).toLocalDate());
            } else if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                int row = vista.servicioTabla.getSelectedRow();
                vista.comboCliente.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,1)));
                vista.comboEmpleado.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,2)));
                vista.comboServicio.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,3)));
                vista.comboEstilo.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,4)));
                vista.txtPrecio.setText(String.valueOf(vista.servicioTabla.getValueAt(row,5)));
                vista.fechaCita.setDate((Date.valueOf(String.valueOf(vista.servicioTabla.getValueAt(row,6)))).toLocalDate());
                //se borran los campos cuando la tabla no esta seleccionada
            } else if (e.getValueIsAdjusting()
                    && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                    borrarCamposCliente();
                } else if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                    borrarCamposEmpleado();
                } else if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                    borrarCamposServicio();
                }
            }
        }
    }

    void iniciar(){
        vista.clienteTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel= vista.clienteTabla.getSelectionModel();
        cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cellSelectionModel.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting() &&!((ListSelectionModel) e.getSource()).isSelectionEmpty()){
                    if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                        int row = vista.clienteTabla.getSelectedRow();
                        vista.txtNombreCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,1)));
                        vista.txtApellidosCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,2)));
                        vista.txtTelefonoCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,3)));
                        vista.txtEmailCliente.setText(String.valueOf(vista.clienteTabla.getValueAt(row,4)));
                        vista.fechaNacimiento.setDate((Date.valueOf(String.valueOf(vista.clienteTabla.getValueAt(row,5)))).toLocalDate());
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                            borrarCamposCliente();
                        } else if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                            borrarCamposEmpleado();
                        } else if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                            borrarCamposServicio();
                        }
                    }
                }
            }
        });

        vista.empleadoTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel2= vista.empleadoTabla.getSelectionModel();
        cellSelectionModel2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cellSelectionModel2.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting() &&!((ListSelectionModel) e.getSource()).isSelectionEmpty()){
                    if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                        int row = vista.empleadoTabla.getSelectedRow();
                        vista.txtNombreEmpleado.setText(String.valueOf(vista.empleadoTabla.getValueAt(row,1)));
                        vista.txtApellidosEmpleado.setText(String.valueOf(vista.empleadoTabla.getValueAt(row,2)));
                        vista.txtTelefonoEmpleado.setText(String.valueOf(vista.empleadoTabla.getValueAt(row,3)));
                        vista.txtEmailEmpleado.setText(String.valueOf(vista.empleadoTabla.getValueAt(row,4)));
                        vista.comboEspecialidad.setSelectedItem(String.valueOf(vista.empleadoTabla.getValueAt(row,5)));
                        vista.fechaContratacion.setDate((Date.valueOf(String.valueOf(vista.empleadoTabla.getValueAt(row,6)))).toLocalDate());
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                            borrarCamposCliente();
                        } else if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                            borrarCamposEmpleado();
                        } else if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                            borrarCamposServicio();
                        }
                    }
                }
            }
        });

        vista.servicioTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel3= vista.servicioTabla.getSelectionModel();
        cellSelectionModel3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cellSelectionModel3.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting() &&!((ListSelectionModel) e.getSource()).isSelectionEmpty()){
                    if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                        int row = vista.servicioTabla.getSelectedRow();
                        vista.comboCliente.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,1)));
                        vista.comboEmpleado.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,2)));
                        vista.comboServicio.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,3)));
                        vista.comboEstilo.setSelectedItem(String.valueOf(vista.servicioTabla.getValueAt(row,4)));
                        vista.txtPrecio.setText(String.valueOf(vista.servicioTabla.getValueAt(row,5)));
                        vista.fechaCita.setDate((Date.valueOf(String.valueOf(vista.servicioTabla.getValueAt(row,6)))).toLocalDate());
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.clienteTabla.getSelectionModel())) {
                            borrarCamposCliente();
                        } else if (e.getSource().equals(vista.empleadoTabla.getSelectionModel())) {
                            borrarCamposEmpleado();
                        } else if (e.getSource().equals(vista.servicioTabla.getSelectionModel())) {
                            borrarCamposServicio();
                        }
                    }
                }
            }
        });
    }

    public void refrescarTodo() {
        refrescarClientes();
        refrescarEmpleados();
        refrescarServicios();
        refrescar = false;
    }

    private void refrescarClientes() {
        try {
            vista.clienteTabla.setModel(contruirTableModelClientes(modelo.consultarCliente()));
            vista.comboCliente.removeAllItems();
            // 0       2        1
            // 1 - apellidos, nombre
            for (int i = 0; i < vista.dtmClientes.getRowCount(); i++) {
                vista.comboCliente.addItem(vista.dtmClientes.getValueAt(i, 0) + " - " +
                        vista.dtmClientes.getValueAt(i, 2) + ", " + vista.dtmClientes.getValueAt(i, 1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void refrescarEmpleados() {
        try {
            vista.empleadoTabla.setModel(contruirTableModelEmpleados(modelo.consultarEmpleado()));
            vista.comboEmpleado.removeAllItems();
            // 0       2        1
            // 1 - apellidos, nombre
            for (int i = 0; i < vista.dtmEmpleados.getRowCount(); i++) {
                vista.comboEmpleado.addItem(vista.dtmEmpleados.getValueAt(i, 0) + " - " +
                        vista.dtmEmpleados.getValueAt(i, 2) + ", " + vista.dtmEmpleados.getValueAt(i, 1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void refrescarServicios() {
        try {
            vista.servicioTabla.setModel(contruirTableModelServicios(modelo.consultarServicios()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void setDataVector(ResultSet rs, int columnCount, Vector<Vector<Object>> data) throws SQLException {
        while (rs.next()) {
            Vector<Object> vector = new Vector<>();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                vector.add(rs.getObject(columnIndex));
            }
            data.add(vector);
        }
    }

    private DefaultTableModel contruirTableModelClientes(ResultSet rs) throws SQLException {
        //devuelve un objeto que describe las columnas de la tabla de ese resultSet
        ResultSetMetaData metaData = rs.getMetaData();

        //nombres de columnas
        Vector<String> columNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columNames.add(metaData.getColumnName(column));
        }
        //datos de la tabla
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmClientes.setDataVector(data, columNames);
        return vista.dtmClientes;
    }
    private DefaultTableModel contruirTableModelEmpleados(ResultSet rs) throws SQLException {
        //devuelve un objeto que describe las columnas de la tabla de ese resultSet
        ResultSetMetaData metaData = rs.getMetaData();

        //nombres de columnas
        Vector<String> columNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columNames.add(metaData.getColumnName(column));
        }
        //datos de la tabla
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmEmpleados.setDataVector(data, columNames);
        return vista.dtmEmpleados;
    }
    private DefaultTableModel contruirTableModelServicios(ResultSet rs) throws SQLException {
        //devuelve un objeto que describe las columnas de la tabla de ese resultSet
        ResultSetMetaData metaData = rs.getMetaData();

        //nombres de columnas
        Vector<String> columNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int column = 1; column <= columnCount; column++) {
            columNames.add(metaData.getColumnName(column));
        }
        //datos de la tabla
        Vector<Vector<Object>> data = new Vector<>();
        setDataVector(rs, columnCount, data);

        vista.dtmServicios.setDataVector(data, columNames);
        return vista.dtmServicios;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "Opciones":
                vista.adminPasswordDialog.setVisible(true);
                break;
            case "Desconectar":
                modelo.desconectar();
                break;
            case "salir":
                System.exit(0);
                break;
            case "abrirOpciones":
                if (String.valueOf(vista.adminPassword.getPassword()).equalsIgnoreCase(modelo.getAdminPassword())) {
                    vista.adminPassword.setText("");
                    vista.adminPasswordDialog.dispose();
                    vista.optionDialog.setVisible(true);
                } else {
                    Util.showErrorAlert("La contraseña introducida no es correcta");
                }
                break;
            case "guardarOpciones":
                modelo.setPropValues(vista.optionDialog.txtIP.getText(),
                        vista.optionDialog.txtUsuario.getText(),
                        String.valueOf(vista.optionDialog.pfPass.getPassword()),
                        String.valueOf(vista.optionDialog.pfAdmin.getPassword()));
                vista.optionDialog.dispose();
                vista.dispose();
                new Controlador(new Modelo(), new Vista());
                break;
            case "AnadirCliente":
                try {
                    if (comprobarClienteVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.clienteTabla.clearSelection();
                    } else if (modelo.clienteNombreYaExiste(vista.txtNombreCliente.getText(), vista.txtApellidosCliente.getText())) {
                        Util.showErrorAlert("Ese nombre ya existe. \n Introduce otro cliente diferente");
                        vista.clienteTabla.clearSelection();
                    } else {
                        modelo.insertarCliente(
                                vista.txtNombreCliente.getText(),
                                vista.txtApellidosCliente.getText(),
                                vista.txtTelefonoCliente.getText(),
                                vista.txtEmailCliente.getText(),
                                vista.fechaNacimiento.getDate());
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.clienteTabla.clearSelection();
                }
                borrarCamposCliente();
                refrescarClientes();
                break;
            case "ModificarCliente":
                try {
                    if (comprobarClienteVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.clienteTabla.clearSelection();
                    }
                    else {
                        modelo.modificarCliente(
                                vista.txtNombreCliente.getText(),
                                vista.txtApellidosCliente.getText(),
                                vista.txtTelefonoCliente.getText(),
                                vista.txtEmailCliente.getText(),
                                vista.fechaNacimiento.getDate(),
                                Integer.parseInt(String.valueOf(vista.clienteTabla.getValueAt(vista.clienteTabla.getSelectedRow(), 0))));
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.clienteTabla.clearSelection();
                }
                borrarCamposCliente();
                refrescarClientes();
                break;
            case "EliminarCliente":
                modelo.borrarCliente(Integer.parseInt(String.valueOf(vista.clienteTabla.getValueAt(vista.clienteTabla.getSelectedRow(), 0))));
                borrarCamposCliente();
                refrescarClientes();
                break;
            case "AnadirEmpleado":
                try {
                    if (comprobarEmpleadoVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.empleadoTabla.clearSelection();
                    } else if (modelo.telefonoEmpleadoYaExiste(vista. txtTelefonoEmpleado.getText())) {
                        Util.showErrorAlert("Ese telefono ya existe. \n Introduce otro empleado diferente");
                        vista.empleadoTabla.clearSelection();
                    } else {
                        modelo.insertarEmpleado(
                                vista.txtNombreEmpleado.getText(),
                                vista.txtApellidosEmpleado.getText(),
                                vista.txtTelefonoEmpleado.getText(),
                                vista.txtEmailEmpleado.getText(),
                                String.valueOf(vista.comboEspecialidad.getSelectedItem()),
                                vista.fechaContratacion.getDate());
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.empleadoTabla.clearSelection();
                }
                borrarCamposEmpleado();
                refrescarEmpleados();
                break;
            case "ModificarEmpleado":
                try {
                    if (comprobarEmpleadoVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.empleadoTabla.clearSelection();
                    }
                    else {
                        modelo.modificarEmpleado(
                                vista.txtNombreEmpleado.getText(),
                                vista.txtApellidosEmpleado.getText(),
                                vista.txtTelefonoEmpleado.getText(),
                                vista.txtEmailEmpleado.getText(),
                                String.valueOf(vista.comboEspecialidad.getSelectedItem()),
                                vista.fechaContratacion.getDate(),
                                Integer.parseInt(String.valueOf(vista.empleadoTabla.getValueAt(vista.empleadoTabla.getSelectedRow(), 0))));
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.empleadoTabla.clearSelection();
                }
                borrarCamposEmpleado();
                refrescarEmpleados();
                break;
            case "EliminarEmpleado":
                modelo.borrarEmpleado(Integer.parseInt(String.valueOf(vista.empleadoTabla.getValueAt(vista.empleadoTabla.getSelectedRow(), 0))));
                borrarCamposEmpleado();
                refrescarEmpleados();
                break;
            case "AnadirServicio":
                try {
                    if (comprobarServicioVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.servicioTabla.clearSelection();
                    } else if (modelo.servicioYaExiste(String.valueOf(vista.fechaCita.getDate()))) {
                        Util.showErrorAlert("Ya existe un servicio en esa fecha \n Introduce otra fecha diferente");
                        vista.servicioTabla.clearSelection();
                    } else {
                        modelo.insertarServicio(
                                String.valueOf(vista.comboCliente.getSelectedItem()),
                                String.valueOf(vista.comboEmpleado.getSelectedItem()),
                                String.valueOf(vista.comboServicio.getSelectedItem()),
                                String.valueOf(vista.comboEstilo.getSelectedItem()),
                                vista.txtPrecio.getText(),
                                vista.fechaCita.getDate());
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.servicioTabla.clearSelection();
                }
                borrarCamposServicio();
                refrescarServicios();
                break;
            case "ModificarServicio":
                try {
                    if (comprobarServicioVacio()) {
                        Util.showErrorAlert("Rellena todos los campos");
                        vista.servicioTabla.clearSelection();
                    }
                    else {
                        modelo.modificarServicio(
                                String.valueOf(vista.comboCliente.getSelectedItem()),
                                String.valueOf(vista.comboEmpleado.getSelectedItem()),
                                String.valueOf(vista.comboServicio.getSelectedItem()),
                                String.valueOf(vista.comboEstilo.getSelectedItem()),
                                vista.txtPrecio.getText(),
                                vista.fechaCita.getDate(),
                                Integer.parseInt(String.valueOf(vista.servicioTabla.getValueAt(vista.servicioTabla.getSelectedRow(), 0))));
                    }
                }catch(NumberFormatException nfe){
                    Util.showErrorAlert("Introduce numeros en los campos que lo requieren");
                    vista.servicioTabla.clearSelection();
                }
                borrarCamposServicio();
                refrescarServicios();
                break;
            case "EliminarServicio":
                modelo.borrarServicio(Integer.parseInt(String.valueOf(vista.servicioTabla.getValueAt(vista.servicioTabla.getSelectedRow(), 0))));
                borrarCamposServicio();
                refrescarServicios();
                break;
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }




    // NO SE USAN
    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }


}
