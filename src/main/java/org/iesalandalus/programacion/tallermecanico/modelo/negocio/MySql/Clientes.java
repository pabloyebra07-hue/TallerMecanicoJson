package org.iesalandalus.programacion.tallermecanico.modelo.negocio.MySql;

import org.iesalandalus.programacion.tallermecanico.modelo.TallerMecanicoExcepcion;
import org.iesalandalus.programacion.tallermecanico.modelo.dominio.Cliente;
import org.iesalandalus.programacion.tallermecanico.modelo.negocio.IClientes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Clientes implements IClientes {

    private static Clientes instancia;
    private Connection conexion;


    public static Clientes getInstancia() {
        if (instancia == null) {
            instancia = new Clientes();
        }
        return instancia;
    }

    @Override
    public void comenzar() {
        conexion = MySQL.getConnection(); //Hacer conexion a la BD
    }

    @Override
    public void terminar() {
        MySQL.cerrarConexion(); //Terminar conexion a la BD
    }

    @Override
    public List<Cliente> get() {
        if (conexion == null){
            System.out.println("La conexión es nula");
        }
        List<Cliente> listaClientes = new ArrayList<>();
        String sql = "SELECT * FROM clietnes";

        try {
            Statement sentencia = conexion.createStatement(); //Creo la consulta con Statement
            ResultSet resultado = sentencia.executeQuery(sql); //La ejecuto con executeQuery()

            while (resultado.next()){
                Cliente cliente = new Cliente(resultado.getString("nombre"),
                        resultado.getString("dni"),
                        resultado.getString("telefono"));
                listaClientes.add(cliente);
            }
            resultado.close();
            sentencia.close();

        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return listaClientes;
    }

    @Override
    public void insertar(Cliente cliente) throws TallerMecanicoExcepcion {
        int cantidad = 0;
        if (buscar(cliente) != null){
            System.out.println("El cliente a insertar existe:" +cliente.getDni());
        }else {
            String sql = "INSERT INTO clientes (nombre, dni, telefono) VALUES (?, ?, ?)";
            try {
                System.out.println("Sentencia " +sql);
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                sentencia.setString(1, cliente.getNombre());
                sentencia.setString(2, cliente.getDni());
                sentencia.setString(3, cliente.getTelefono());
                int filas = sentencia.executeUpdate();
                System.out.println("Insertado:" + filas);
                sentencia.close();

            } catch (SQLException e){
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public Cliente modificar(Cliente cliente, String nombre, String telefono) throws TallerMecanicoExcepcion {
        return null;
    }

    @Override
    public Cliente buscar(Cliente cliente) {
        return null;
    }

    @Override
    public void borrar(Cliente cliente) throws TallerMecanicoExcepcion {

    }
}
