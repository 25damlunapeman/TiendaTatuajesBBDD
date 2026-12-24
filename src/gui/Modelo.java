package gui;

import java.io.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.Properties;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private String adminPassword;
    private Connection conexion;

    public Modelo(){
        getPropValues();
    }
    public String getIp() {
        return ip;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    void getPropValues() {
        //coger datos de las variables que almacenan los datos del cuadro de dialog de opciones
        InputStream inputStream = null;
        try {
            Properties prop = new Properties();
            String propFileName = "config.properties";
            inputStream = new FileInputStream(propFileName);

            prop.load(inputStream);
            ip = prop.getProperty("ip");
            user = prop.getProperty("user");
            password = prop.getProperty("pass");
            adminPassword = prop.getProperty("admin");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Exception " + e);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void setPropValues(String ip, String user, String pass, String adminPass) {
        try {
            Properties prop = new Properties();
            prop.setProperty("ip", ip);
            prop.setProperty("user", user);
            prop.setProperty("pass", pass);
            prop.setProperty("admin", adminPass);

            OutputStream out = new FileOutputStream("config.properties");
            prop.store(out,null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.ip=ip;
        this.user=user;
        this.password=pass;
        this.adminPassword=adminPass;
    }

    void conectar() {
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/tienda_tatuajes", user, password);
            System.out.println("Conexion realizada correctamente");
        } catch (SQLException e) {
            System.out.println("Error al conectar");
            try {
                conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/tienda_tatuajes", user, password);
                PreparedStatement statement = null;

                //leo el fichero y lo guardo todo en un solo String
                String code = leerFichero();
                //construyo un vector que tiene en cada componente una sentencia
                //porque yo he construido un fichero que separa con --
                String[] query = code.split("--");
                //recorremos el vector
                //una a una ejecutamos las sentencias
                for (String aQuery : query) {
                    statement = conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement != null;
                statement.close();

            } catch (SQLException | IOException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }

    private String leerFichero() throws IOException {
        //leemos el fichero basedatos_java.sql
        BufferedReader reader = new BufferedReader(new FileReader("TiendaTatuajes_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    void desconectar() {
        try {
            conexion.close();
            conexion = null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void insertarCliente(String nombre, String apellido, String telefono, String email, LocalDate fechaNacimiento){
        String sentenciaSql = "INSERT INTO clientes(nombre, apellidos, telefono, email, fechaNacimiento) "+
                "VALUES (?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2,apellido);
            sentencia.setString(3,telefono);
            sentencia.setString(4,email);
            sentencia.setDate(5, Date.valueOf(fechaNacimiento));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    void insertarEmpleado(String nombre, String apellidos, String telefono,String email, String especialidad, LocalDate fechaContratacion) {
        String sentenciaSql = "INSERT INTO empleados(nombre,apellidos,telefono,email, especialidad, fechaContratacion) "+
                "VALUES (?,?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,nombre);
            sentencia.setString(2,apellidos);
            sentencia.setString(3,telefono);
            sentencia.setString(4,email);
            sentencia.setString(5,especialidad);
            sentencia.setDate(6,Date.valueOf(fechaContratacion));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia !=null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }
    void insertarServicio(String cliente, String empleado, String tipoServicio, String estiloTatuaje, String precio, LocalDate fechaCita){
        String sentenciaSql= "INSERT INTO servicios (idCliente, idEmpleado, tipoServicio, estiloTatuaje, precio, fechaCita) "+
                "VALUES (?,?,?,?,?,?)";
        PreparedStatement sentencia= null;

        int idCliente = Integer.valueOf(cliente.split(" ")[0]);
        int idEmpleado = Integer.valueOf(empleado.split(" ")[0]);

        try {
            sentencia= conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1,idCliente);
            sentencia.setInt(2,idEmpleado);
            sentencia.setString(3,tipoServicio);
            sentencia.setString(4,estiloTatuaje);
            sentencia.setFloat(5, Float.parseFloat(precio));
            sentencia.setDate(6,Date.valueOf(fechaCita));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    void modificarCliente (String nombre, String apellido, String telefono, String email, LocalDate fechaNacimiento, int idCliente){
        String sentenciaSql = "UPDATE clientes SET nombre=?, apellidos=?, telefono=?, email=?, fechaNacimiento=? WHERE idCliente=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2,apellido);
            sentencia.setString(3,telefono);
            sentencia.setString(4,email);
            sentencia.setDate(5, Date.valueOf(fechaNacimiento));
            sentencia.setInt(6,idCliente);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    void modificarEmpleado (String nombre, String apellidos, String telefono,String email, String especialidad, LocalDate fechaContratacion, int idEmpleado) {
        String sentenciaSql = "UPDATE empleados SET nombre=?, apellidos=?, telefono=?, email=?, especialidad=?, fechaContratacion=? WHERE idEmpleado=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,nombre);
            sentencia.setString(2,apellidos);
            sentencia.setString(3,telefono);
            sentencia.setString(4,email);
            sentencia.setString(5,especialidad);
            sentencia.setDate(6,Date.valueOf(fechaContratacion));
            sentencia.setInt(7,idEmpleado);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia !=null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }
    void modificarServicio (String cliente, String empleado, String tipoServicio, String estiloTatuaje, String precio, LocalDate fechaCita, int idServicio){
        String sentenciaSql= "UPDATE servicios SET idCliente=?, idEmpleado=?,tipoServicio=?, estiloTatuaje=?, precio=?, fechaCita=? WHERE idServicio=?";
        PreparedStatement sentencia= null;

        int idCliente = Integer.valueOf(cliente.split(" ")[0]);
        int idEmpleado = Integer.valueOf(empleado.split(" ")[0]);

        try {
            sentencia= conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1,idCliente);
            sentencia.setInt(2,idEmpleado);
            sentencia.setString(3,tipoServicio);
            sentencia.setString(4,estiloTatuaje);
            sentencia.setFloat(5, Float.parseFloat(precio));
            sentencia.setDate(6,Date.valueOf(fechaCita));
            sentencia.setInt(7,idServicio);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if(sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarCliente(int idCliente) {
        String sentenciaSql = "DELETE FROM clientes WHERE idCliente = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idCliente);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void borrarEmpleado(int idEmpleado) {
        String sentenciaSql = "DELETE FROM empleados WHERE idEmpleado = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idEmpleado);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void borrarServicio(int idServicio) {
        String sentenciaSql = "DELETE FROM servicios WHERE idServicio = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idServicio);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    ResultSet consultarCliente() throws SQLException {
        String sentenciaSql = "SELECT idCliente as 'ID', " +
                "nombre as 'Nombre cliente', " +
                "apellidos as 'Apellidos cliente', " +
                "telefono as 'Teléfono cliente', " +
                "email as 'Email cliente', " +
                "fechaNacimiento as 'Fecha nacimiento' " +
                "FROM clientes";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }
    ResultSet consultarEmpleado() throws SQLException {
        String sentenciaSql = "SELECT idEmpleado as 'ID', " +
                "nombre as 'Nombre empleado', " +
                "apellidos as 'Apellidos empleado', " +
                "telefono as 'Teléfono empleado', " +
                "email as 'Email empleado', " +
                "especialidad as 'Especialidad', " +
                "fechaContratacion as 'Fecha contratación' " +
                "FROM empleados";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }
    ResultSet consultarServicios() throws SQLException {
        String sentenciaSql = "SELECT s.idServicio as 'ID', " +
                "concat(c.idCliente, ' - ', c.apellidos, ', ', c.nombre) as 'Cliente', " +
                "concat(e.idEmpleado, ' - ', e.apellidos, ', ', e.nombre) as 'Empleado', " +
                "s.tipoServicio as 'Tipo de servicio', " +
                "s.estiloTatuaje as 'Estilo de tatuaje', " +
                "s.precio as 'Precio', " +
                "s.fechaCita as 'Fecha cita' " +
                "FROM servicios as s " +
                "inner join empleados as e " +
                "on e.idEmpleado = s.idEmpleado " +
                "inner join clientes as c " +
                "on c.idCliente = s.idCliente";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    public boolean clienteNombreYaExiste(String nombre, String apellidos){
        String nombreCompleto=apellidos+", "+nombre;
        String consulta="SELECT existeCliente(?)";
        PreparedStatement function;
        boolean nameExists=false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombreCompleto);
            ResultSet rs = function.executeQuery();
            rs.next();
            nameExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nameExists;
    }

    public boolean telefonoEmpleadoYaExiste(String telefono){
        String consulta="SELECT existeTelefonoEmpleado(?)";
        PreparedStatement function;
        boolean telefonoEmpleadoExists=false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,telefono);
            ResultSet rs = function.executeQuery();
            rs.next();
            telefonoEmpleadoExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return telefonoEmpleadoExists;
    }

    public boolean servicioYaExiste(String fechaCita){
        String consulta="SELECT existeServicio(?)";
        PreparedStatement function;
        boolean servicioExists=false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1, String.valueOf(fechaCita));
            ResultSet rs= function.executeQuery();
            rs.next();
            servicioExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return servicioExists;
    }



}
