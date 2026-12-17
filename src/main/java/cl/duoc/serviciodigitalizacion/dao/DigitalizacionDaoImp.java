package cl.duoc.serviciodigitalizacion.dao;

import cl.duoc.serviciodigitalizacion.database.DatabaseConnection;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Plano;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.model.Fotografia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DigitalizacionDaoImp implements DigitalizacionDao{
    public List<TrabajoDigitalizacion> listarTodos() throws PersistenciaException{
        List<TrabajoDigitalizacion> listaTrabajos = new ArrayList<>();
        String sql = "SELECT * FROM servicio ORDER BY id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("id_tipo");
                if (tipo == 1) {
                    listaTrabajos.add(new DocEncuadernado(rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("estado"),
                            rs.getString("nombre_institucion"),
                            rs.getInt("paginas"),
                            rs.getString("conservacion")));
                }else if(tipo == 2){
                    listaTrabajos.add(new Fotografia(rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("estado"),
                            rs.getString("nombre_institucion"),
                            rs.getInt("cantidad_imagenes"),
                            rs.getString("resolucion"),
                            rs.getBoolean("color")));
                }else if(tipo == 3){
                    listaTrabajos.add(new Plano(rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descripcion"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("estado"),
                            rs.getString("nombre_institucion"),
                            rs.getInt("cantidad_laminas"),
                            rs.getString("formato")));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException(" al listar los trabajos desde la base de datos");
        }catch (IllegalArgumentException e){
            throw new PersistenciaException("al listar desde la base de datos :"+e.getMessage());
        }
        return listaTrabajos;
    }

    public void insertar(TrabajoDigitalizacion digi) throws PersistenciaException {
        try {
            if (digi instanceof DocEncuadernado ){
                DocEncuadernado doc = (DocEncuadernado) digi;
                String sql = "INSERT INTO servicio(codigo, descripcion, fecha,estado,nombre_institucion,paginas,conservacion,id_tipo) VALUES (?,?,?,?,?,?,?,?)";

                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, doc.getCodigo());
                ps.setString(2, doc.getDescripcion());
                ps.setDate(3, Date.valueOf(doc.getFecha()));
                ps.setString(4,doc.getEstado());
                ps.setString(5,doc.getNombreInstitucion());
                ps.setInt(6, doc.getPaginas());
                ps.setString(7,doc.getConservacion());
                ps.setInt(8, 1);
                ps.executeUpdate();
            }else if (digi instanceof Fotografia ){
                Fotografia foto = (Fotografia) digi;
                String sql = "INSERT INTO servicio(codigo, descripcion, fecha,estado,nombre_institucion,resolucion,cantidad_imagenes,color,id_tipo) VALUES (?,?,?,?,?,?,?,?,?)";
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, foto.getCodigo());
                ps.setString(2, foto.getDescripcion());
                ps.setDate(3, Date.valueOf(foto.getFecha()));
                ps.setString(4,foto.getEstado());
                ps.setString(5,foto.getNombreInstitucion());
                ps.setString(6, foto.getResolucion());
                ps.setInt(7,foto.getCanImagenes());
                ps.setBoolean(8,foto.isAColor());
                ps.setInt(9, 2);
                ps.executeUpdate();
            }else if (digi instanceof Plano ){
                Plano plano = (Plano) digi;
                String sql = "INSERT INTO servicio(codigo, descripcion, fecha,estado,nombre_institucion,cantidad_laminas,formato,id_tipo) VALUES (?,?,?,?,?,?,?,?)";
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, plano.getCodigo());
                ps.setString(2, plano.getDescripcion());
                ps.setDate(3, Date.valueOf(plano.getFecha()));
                ps.setString(4,plano.getEstado());
                ps.setString(5,plano.getNombreInstitucion());
                ps.setInt(56, plano.getCantLaminas());
                ps.setString(7,plano.getFormato());
                ps.setInt(8, 3);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("al insertar en bd");
        }

    }

    public void actualizar(TrabajoDigitalizacion digitalizacion) throws PersistenciaException {
        try {
            if (digitalizacion instanceof DocEncuadernado) {
                DocEncuadernado doc=(DocEncuadernado) digitalizacion;
                System.out.println(doc.getId());
                String sql = "UPDATE servicio SET codigo=?, descripcion=?, fecha=?,estado=?,nombre_institucion=?,paginas=?,conservacion=?,id_tipo=1 WHERE id=?";
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, doc.getCodigo());
                ps.setString(2, doc.getDescripcion());
                ps.setDate(3, Date.valueOf(doc.getFecha()));
                ps.setString(4, doc.getEstado());
                ps.setString(5,doc.getNombreInstitucion());
                ps.setInt(6, doc.getPaginas());
                ps.setString(7,doc.getConservacion());
                ps.setInt(8,doc.getId());
                ps.executeUpdate();
            }else if (digitalizacion instanceof Fotografia) {
                Fotografia foto = (Fotografia) digitalizacion;
                System.out.println(foto.getId());
                String sql = "UPDATE servicio SET codigo=?, descripcion=?, fecha=?,estado=?,nombre_institucion=?,resolucion=?,cantidad_imagenes=?,color=?,id_tipo=2 WHERE id=?";
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, foto.getCodigo());
                ps.setString(2, foto.getDescripcion());
                ps.setDate(3, Date.valueOf(foto.getFecha()));
                ps.setString(4, foto.getEstado());
                ps.setString(5,foto.getNombreInstitucion());
                ps.setString(6, foto.getResolucion());
                ps.setInt(7, foto.getCanImagenes());
                ps.setBoolean(8, foto.isAColor());
                ps.setInt(9, foto.getId());
                ps.executeUpdate();
            }else if(digitalizacion instanceof Plano){
                Plano plano = (Plano) digitalizacion;
                System.out.println(plano.getId());
                String sql = "UPDATE servicio SET codigo=?, descripcion=?, fecha=?,estado=?,nombre_institucion=?,cantidad_laminas=?,formato=?,id_tipo=3 WHERE id=?";
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, plano.getCodigo());
                ps.setString(2, plano.getDescripcion());
                ps.setDate(3, Date.valueOf(plano.getFecha()));
                ps.setString(4, plano.getEstado());
                ps.setString(5,plano.getNombreInstitucion());
                ps.setInt(6, plano.getCantLaminas());
                ps.setString(7, plano.getFormato());
                ps.setInt(8, plano.getId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("al actualizar en bd");
        }

    }

    public void eliminar(int idd){
        String sql = "DELETE FROM servicio WHERE id=?";
        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}