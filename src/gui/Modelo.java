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

    public Modelo() {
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
            Properties properties = new Properties();
            String propFileName = "config.properties";
            inputStream = new FileInputStream(propFileName);

            properties.load(inputStream);
            ip = properties.getProperty("ip");
            user = properties.getProperty("user");
            password = properties.getProperty("pass");
            adminPassword = properties.getProperty("admin");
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

    void conectar() {
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/mibase", user, password);
        } catch (SQLException e) {
            try {
                conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/mibase", user, password);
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
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("tiendaVideojuegos_java.sql"));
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

    void insertarVideojuego(String titulo, String genero, String plataforma, float precio, LocalDate fechaLanzamiento, String disponibilidad) {
        String sentenciaSql = "INSERT INTO videojuegos(titulo, genero, plataforma, precio, fechaLanzamiento, disponibilidad)" +
                "VALUES (?,?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, titulo);
            sentencia.setString(2, genero);
            sentencia.setString(3, plataforma);
            sentencia.setFloat(4, precio);
            sentencia.setDate(5, Date.valueOf(fechaLanzamiento));
            sentencia.setString(6, disponibilidad);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarCliente() {

    }
}
