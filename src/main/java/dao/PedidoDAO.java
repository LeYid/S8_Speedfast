/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bd.Conexion;
import modelo.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author cami
 */
public class PedidoDAO {
    
    public void insertar(Pedido p) {
        String sql = "INSERT INTO pedido(direccion, distancia, tipo, estado) VALUES (?,?,?,?)";
        
        try (Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { 
            // generamos un ID automático
            
            ps.setString(1, p.getDireccion());
            ps.setDouble(2, p.getDistancia());
            ps.setString(3, p.getTipo());
            ps.setString(4, p.getEstado());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                p.setId(rs.getInt(1)); // asigna el ID generado al objeto
            }
            
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
    
        public List <Pedido> listar() {
            List<Pedido> lista = new ArrayList<>();
            String sql = "SELECT * FROM pedido";
            
            try (Connection con = Conexion.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
                
                while (rs.next()) {
                    Pedido p = new Pedido(
                        rs.getInt("id"), 
                        rs.getString("direccion"),
                        rs.getDouble("distancia"),
                        rs.getString("tipo"),
                        rs.getString("estado")
                );
                lista.add(p);
            }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            return lista;
        }
        
        public void actualizarEstado(int id, String nuevoEstado) {
            String sql = "UPDATE pedido SET estado=? WHERE id=?";
            
            try (Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
                
                ps.setString(1, nuevoEstado);
                ps.setInt(2, id);
                ps.executeUpdate();
                
            } catch (Exception e) {
                    e.printStackTrace();
            }
        } 
            
        public void eliminar(int id) {
            String sql = "DELETE FROM pedido WHERE id=?";
            
            try (Connection con = Conexion.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)) {
                
                ps.setInt(1, id);
                ps.executeUpdate();
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        public void actualizar(Pedido p) {

            String sql = "UPDATE pedido SET tipo=?, direccion=? WHERE id=?";

            try (Connection con = Conexion.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, p.getTipo());
                ps.setString(2, p.getDireccion());
                ps.setInt(3, p.getId());

                ps.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        public void cambiarEstado(int pedidoId, String nuevoEstado) {
            
            String sql = "UPDATE pedido SET estado=? WHERE id=?";
            
            try (Connection con = Conexion.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)) {
                
                ps.setString(1, nuevoEstado);
                ps.setInt(2, pedidoId);
                
                ps.executeUpdate();
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }    
}
