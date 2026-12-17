package gui;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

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
        //refrescarTodo();
        //iniciar();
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

    }
    private void borrarCamposEmpleado(){

    }
    private void borrarCamposServicio(){

    }

    @Override
    public void valueChanged(ListSelectionEvent e) {

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {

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
