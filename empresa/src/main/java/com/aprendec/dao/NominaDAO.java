package com.aprendec.dao;

import com.aprendec.conexion.Conexion;
import com.aprendec.model.Nomina;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NominaDAO {
    private Connection connection;
    private PreparedStatement statement;
    private boolean estadoOperacion;

    // Listar nóminas (con nombre de empleado usando JOIN)
    public List<Nomina> listar() throws SQLException {
        ResultSet resultSet = null;
        List<Nomina> listaNominas = new ArrayList<>();
        String sql = "SELECT n.id_nomina, n.dni_empleado, n.sueldo, e.nombre " +
                     "FROM nominas n INNER JOIN empleados e ON n.dni_empleado = e.dni";
        connection = obtenerConexion();

        try {
            statement = connection.prepareStatement(sql);
            resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Nomina n = new Nomina();
                n.setIdNomina(resultSet.getInt("id_nomina"));
                n.setDniEmpleado(resultSet.getString("dni_empleado"));
                n.setSueldo(resultSet.getInt("sueldo"));
                n.setNombreEmpleado(resultSet.getString("nombre"));
                listaNominas.add(n);
            }
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaNominas;
    }

    // Obtener sueldo por DNI
    public int obtenerSueldoPorDni(String dniEmpleado) throws SQLException {
        int sueldo = -1;
        String sql = "SELECT sueldo FROM nominas WHERE dni_empleado = ?";
        connection = obtenerConexion();

        try {
            statement = connection.prepareStatement(sql);
            statement.setString(1, dniEmpleado);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                sueldo = resultSet.getInt("sueldo");
            }

            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sueldo;
    }

    private Connection obtenerConexion() throws SQLException {
        return Conexion.getConnection();
    }
}
