package dao;

import conexion.ConexionBD;
import modelo.Cita;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

// Clase DAO encargada de las operaciones CRUD
public class CitaDAO {

    // Metodo para insertar una nueva cita
    public void insertar(Cita cita) {

        String sql = "INSERT INTO citas (nombreCliente, servicio, fecha) VALUES (?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cita.getNombreCliente());
            ps.setString(2, cita.getServicio());
            ps.setString(3, cita.getFecha());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error insertar: " + e.getMessage());
        }
    }

    // Metodo para listar todas las citas
    public ArrayList<Cita> listarCitas() {

        ArrayList<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM citas";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cita c = new Cita(
                        rs.getString("nombreCliente"),
                        rs.getString("servicio"),
                        rs.getString("fecha")
                );

                c.setId(rs.getInt("id"));
                lista.add(c);
            }

        } catch (Exception e) {
            System.out.println("Error listar: " + e.getMessage());
        }

        return lista;
    }

    // Metodo para buscar una cita por ID
    public Cita buscarPorId(int id) {

        Cita cita = null;
        String sql = "SELECT * FROM citas WHERE id = ?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cita = new Cita(
                        rs.getString("nombreCliente"),
                        rs.getString("servicio"),
                        rs.getString("fecha")
                );
                cita.setId(rs.getInt("id"));
            }

        } catch (Exception e) {
            System.out.println("Error buscar: " + e.getMessage());
        }

        return cita;
    }

    // Metodo para actualizar una cita
    public void actualizar(Cita cita) {

        String sql = "UPDATE citas SET nombreCliente=?, servicio=?, fecha=? WHERE id=?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cita.getNombreCliente());
            ps.setString(2, cita.getServicio());
            ps.setString(3, cita.getFecha());
            ps.setInt(4, cita.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error actualizar: " + e.getMessage());
        }
    }

    // Metodo para eliminar una cita
    public void eliminar(int id) {

        String sql = "DELETE FROM citas WHERE id=?";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error eliminar: " + e.getMessage());
        }
    }
}