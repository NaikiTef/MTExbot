package tmDataAccess;

import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import tmFramework.tmException;

import tmDataAccess.tmDTO.tmSexoCatalogoDTO;
import tmDataAccess.tmIDAO;

public class tmSexo_DAO extends tmDataHelper implements tmIDAO<tmSexoCatalogoDTO> {

    @Override
    public boolean create(tmSexoCatalogoDTO entity) throws Exception {
        String query = "INSERT INTO tmCatalogo (tmidCatalogoTipo, tmNombre, tmDescripcion) VALUES(?,?,?)";
        try{
            Connection conn = openConnection(); // conectar a la base de datos
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1,2);
            pstmt.setString(2, entity.getTmNombre());
            pstmt.setString(3, entity.getTmDescripcion());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw new tmException(e.getMessage(), getClass().getName(), "create");
        }
    }

    @Override
    public List<tmSexoCatalogoDTO> readAll() throws Exception {
        List<tmSexoCatalogoDTO> tmsexoList = new ArrayList<>();
        String query = "SELECT tmidCatalogo"
                + ",tmidCatalogoTipo"
                + ", tmNombre"
                + ", tmDescripcion"
                + ", tmEstado"
                + ", tmFechaCreacion"
                + ", tmFechaModificacion"
                + " FROM tmCatalogo"
                + " WHERE tmEstado = 'A' "
                + " AND tmidCatalogoTipo = 2 "; // tipo catalogo sexo
        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                tmSexoCatalogoDTO tms = new tmSexoCatalogoDTO(
                        rs.getInt(1), // tmidCatalogo
                        rs.getInt(2), // tmidCatalogoTipo
                        rs.getString(3), // tmNombre
                        rs.getString(4), // tmDescripcion
                        rs.getString(5), // tmEstado
                        rs.getString(6), // tmFechaCreacion
                        rs.getString(7)  // tmFechaModificacion
                );
                tmsexoList.add(tms);
            }
        } catch (SQLException e) {
            throw new tmException(e.getMessage(), getClass().getName(), "readAll");
        }
        return tmsexoList;
    }

    @Override
    public boolean update(tmSexoCatalogoDTO entity) throws Exception {
        LocalDate tmnow = LocalDate.now();
        String query = "UPDATE tmCatalogo SET tmnombre = ?, tmDescripcion = ?, tmFechaModificacion = ? WHERE tmidCatalogo = ?";
        try{
            Connection conn = openConnection(); // conectar a la base de datos
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, entity.getTmNombre());
            pstmt.setString(2, entity.getTmDescripcion());
            pstmt.setString(3, tmnow.toString());
            pstmt.setInt(4, entity.getTmidCatalogo());
            pstmt.executeUpdate();
            return true;
        }
        catch (SQLException e) {
            throw new tmException(e.getMessage(), getClass().getName(), "update");
        }
    }
    

    @Override
    public boolean delete(int id) throws Exception {
        String query = "UPDATE tmCatalogo SET tmEstado = 'I' WHERE tmidCatalogo = ?";
        try{
            Connection conn = openConnection(); // conectar a la base de datos
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        }
        catch (SQLException e) {
            throw new tmException(e.getMessage(), getClass().getName(), "delete");
        }
    }

    @Override
    public tmSexoCatalogoDTO readBy(Integer id) throws Exception {
        tmSexoCatalogoDTO tmoS = new tmSexoCatalogoDTO();
        String query = "SELECT tmidCatalogo"
                + ", tmidCatalogoTipo"
                + ", tmNombre"
                + ", tmDescripcion"
                + ", tmEstado"
                + ", tmFechaCreacion"
                + ", tmFechaModificacion"
                + " FROM tmCatalogo"
                + " WHERE tmEstado = 'A'"
                + " AND tmidCatalogoTipo = 2"
                + " AND tmidCatalogo = " + id.toString();
        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                tmoS = new tmSexoCatalogoDTO(
                        rs.getInt(1), // tmidCatalogo
                        rs.getInt(2), // tmidCatalogoTipo
                        rs.getString(3), // tmNombre
                        rs.getString(4), // tmDescripcion
                        rs.getString(5), // tmEstado
                        rs.getString(6), // tmFechaCreacion
                        rs.getString(7)  // tmFechaModificacion
                );
            }
        } catch (SQLException e) {
            throw new tmException(e.getMessage(), getClass().getName(), "readBy");
        }
        return tmoS;
    }


    @Override
    public Integer getRowCount() throws Exception {
        String query = "SELECT COUNT(*) TotalReg"
                    + " FROM tmCatalogo"
                    + " WHERE tmEstado = 'A'"
                    + " AND tmidCatalogoTipo = 2";
        try {
            Connection conn = openConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e ) {
            throw new tmException(e.getMessage(), getClass().getName(), "getRowCount()");
        }
    }
}