package tmDataAccess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import tmDataAccess.tmDTO.tmEstadoCivilCatalogoDTO;
import tmDataAccess.tmIDAO;

public class tmEstadoCivil_DAO extends tmDataHelper implements tmIDAO<tmEstadoCivilCatalogoDTO> {

    @Override
    public boolean create(tmEstadoCivilCatalogoDTO entity) throws Exception {
        String query = "INSERT INTO tmCatalogo(tmidCatalogoTipo, tmNombre, tmDescripcion) VALUES(?,?,?)";
        try{
            Connection conn = openConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, 3); // 3 para Estado Civil
            pstmt.setString(2, entity.getTmNombre());
            pstmt.setString(3, entity.getTmDescripcion());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }

    @Override
    public List<tmEstadoCivilCatalogoDTO> readAll() throws Exception {
        List<tmEstadoCivilCatalogoDTO> list = new ArrayList<>();
        String query = "SELECT tmidCatalogo"
                        + ", tmidCatalogoTipo"
                        + ", tmNombre"
                        + ", tmDescripcion"
                        + ", tmEstado"
                        + ", tmFechaCreacion"
                        + ", tmFechaModificacion"
                        + " FROM tmCatalogo"
                        + " WHERE tmEstado = 'A' AND tmidCatalogoTipo = 3";

        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                tmEstadoCivilCatalogoDTO dto = new tmEstadoCivilCatalogoDTO(
                    rs.getInt(1),
                    rs.getInt(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7)
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            throw e;
        }
        return list;
    }

    @Override
    public boolean update(tmEstadoCivilCatalogoDTO entity) throws Exception {
        LocalDate tmnow = LocalDate.now();
        String query = "UPDATE tmCatalogo SET tmNombre = ?, tmDescripcion = ?, tmFechaModificacion = ? WHERE tmidCatalogo = ?";
        try{
            Connection conn = openConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, entity.getTmNombre());
            pstmt.setString(2, entity.getTmDescripcion());
            pstmt.setString(3, tmnow.toString());
            pstmt.setInt(4, entity.getTmidCatalogo());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String query = "UPDATE tmCatalogo SET tmEstado = 'I' WHERE tmidCatalogo = ?";
        try{
            Connection conn = openConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }

    @Override
    public tmEstadoCivilCatalogoDTO readBy(Integer id) throws Exception {
        tmEstadoCivilCatalogoDTO dto = new tmEstadoCivilCatalogoDTO();
        String query = "SELECT tmidCatalogo"
                        + ", tmidCatalogoTipo"
                        + ", tmNombre"
                        + ", tmDescripcion"
                        + ", tmEstado"
                        + ", tmFechaCreacion"
                        + ", tmFechaModificacion"
                        + " FROM tmCatalogo"
                        + " WHERE tmidCatalogo = " + id;
        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                dto = new tmEstadoCivilCatalogoDTO(
                    rs.getInt(1),
                    rs.getInt(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getString(6),
                    rs.getString(7)
                );
            }
        } catch (SQLException e) {
            throw e;
        }
        return dto;
    }

    @Override
    public Integer getRowCount() throws Exception {
        String query = "SELECT COUNT(*)"
                + " FROM tmCatalogo"
                + " WHERE tmidCatalogoTipo = 3";
        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            throw e;
        }
    }
}
