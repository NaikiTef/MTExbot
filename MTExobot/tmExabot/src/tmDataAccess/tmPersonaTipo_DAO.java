package tmDataAccess;

import java.sql.Statement;
import java.time.LocalDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import tmDataAccess.tmDTO.tmPersonaTipoDTO;
import tmDataAccess.tmIDAO;

public class tmPersonaTipo_DAO extends tmDataHelper implements tmIDAO<tmPersonaTipoDTO> {

	@Override
	public boolean create(tmPersonaTipoDTO entity) throws Exception {
		String query = "INSERT INTO tmCatalogo (tmidCatalogoTipo, tmNombre, tmDescripcion) VALUES(?,?,?)";
		try{
			Connection conn = openConnection();
			PreparedStatement pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, 1); // 1 para PersonaTipo
			pstmt.setString(2, entity.getTmNombre());
			pstmt.setString(3, entity.getTmDescripcion());
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			throw e;
		}
	}

	@Override
	public List<tmPersonaTipoDTO> readAll() throws Exception {
		List<tmPersonaTipoDTO> list = new ArrayList<>();
		String query = "SELECT tmidCatalogo"
				+ ", tmidCatalogoTipo"
				+ ", tmNombre"
				+ ", tmDescripcion"
				+ ", tmEstado"
				+ ", tmFechaCreacion"
				+ ", tmFechaModificacion"
				+ " FROM tmCatalogo"
				+ " WHERE tmEstado = 'A' "
				+ " AND tmidCatalogoTipo = 1";
		try {
			Connection conn = openConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			while (rs.next()) {
				tmPersonaTipoDTO dto = new tmPersonaTipoDTO(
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
	public boolean update(tmPersonaTipoDTO entity) throws Exception {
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
		}
		catch (SQLException e) {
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
		}
		catch (SQLException e) {
			throw e;
		}
	}

	@Override
	public tmPersonaTipoDTO readBy(Integer id) throws Exception {
		tmPersonaTipoDTO dto = new tmPersonaTipoDTO();
		String query = "SELECT tmidCatalogo"
				+ ", tmidCatalogoTipo"
				+ ", tmNombre"
				+ ", tmDescripcion"
				+ ", tmEstado"
				+ ", tmFechaCreacion"
				+ ", tmFechaModificacion"
				+ " FROM tmCatalogo"
				+ " WHERE tmEstado = 'A'"
				+ " AND tmidCatalogoTipo = 1"
				+ " AND tmidCatalogo = " + id.toString();
		try {
			Connection conn = openConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			while (rs.next()) {
				dto = new tmPersonaTipoDTO(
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
		String query = "SELECT COUNT(*) TotalReg"
					+ " FROM tmCatalogo"
					+ " WHERE tmEstado = 'A'"
					+ " AND tmidCatalogoTipo = 1";
		try {
			Connection conn = openConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			if (rs.next()) {
				return rs.getInt(1);
			}
			return 0;
		} catch (SQLException e ) {
			throw e;
		}
	}

}
