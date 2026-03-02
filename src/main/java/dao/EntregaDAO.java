/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bd.Conexion;
import modelo.Entrega;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

/**
 *
 * @author cami
 */
public class EntregaDAO {
    
    
    public void insertar(Entrega e)  {
        String sql = "INSERT INTO entrega(pedido_id, repartidor_id, fecha_hora) VALUES (?,?,?)";
        
        try (Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, e.getPedidoId());
            ps.setInt(2, e.getRepartidorId());
            ps.setTimestamp(3, Timestamp.valueOf(e.getFechaHora()));
            
            ps.executeUpdate();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public List<Object[]> listar() {
    
            List<Object[]> lista = new ArrayList<>();
    
            String sql = """
                 SELECT e.id, p.id, p.tipo, r.nombre, e.fecha_hora
                 FROM entrega e
                 JOIN pedido p ON e.pedido_id = p.id
                 JOIN repartidor r ON e.repartidor_id = r.id
            """;
    
        try (Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
    
            while (rs.next()) {
    
                int idEntrega = rs.getInt(1);
                int idPedido = rs.getInt(2);
                String tipo = rs.getString(3);
                String nombreRepartidor = rs.getString(4);
                Timestamp ts = rs.getTimestamp(5);
    
                LocalDateTime fechaHora = ts.toLocalDateTime();
    
                lista.add(new Object[] {
                    idPedido,
                    tipo,
                    nombreRepartidor,
                    fechaHora.toLocalDate(),
                    fechaHora.toLocalTime()
                });
            }
    
        } catch (Exception e) {
            e.printStackTrace();
    }
        return lista;
}
    
            
    public void eliminar (int entregaId) {
        
        String sql = "DELETE FROM entrega WHERE id=?";
    
        
        try (Connection con = Conexion.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, entregaId);
            ps.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



