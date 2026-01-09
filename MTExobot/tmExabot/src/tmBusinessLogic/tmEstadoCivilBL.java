package tmBusinessLogic;

import java.util.List;

import tmDataAccess.tmEstadoCivil_DAO;
import tmDataAccess.tmDTO.tmEstadoCivilCatalogoDTO;

public class tmEstadoCivilBL {
    private tmEstadoCivilCatalogoDTO tmEstadoCivil;
    private tmEstadoCivil_DAO tmeDAO = new tmEstadoCivil_DAO();

    public tmEstadoCivilBL() {}

    public List<tmEstadoCivilCatalogoDTO> getAll() throws Exception {
        List<tmEstadoCivilCatalogoDTO> tmlst = tmeDAO.readAll();
        for (tmEstadoCivilCatalogoDTO tme : tmlst) {
            tme.setTmNombre(tme.getTmNombre() != null ? tme.getTmNombre().toUpperCase() : null);
        }
        return tmlst;
    }

    public tmEstadoCivilCatalogoDTO getById(int tmidEstadoCivil) throws Exception {
        tmEstadoCivil = tmeDAO.readBy(tmidEstadoCivil);
        return tmEstadoCivil;
    }

    public boolean create(tmEstadoCivilCatalogoDTO tmEstadoCivilDTO) throws Exception {
        return tmeDAO.create(tmEstadoCivilDTO);
    }

    public boolean update(tmEstadoCivilCatalogoDTO tmEstadoCivilDTO) throws Exception {
        return tmeDAO.update(tmEstadoCivilDTO);
    }

    public boolean delete(int tmidEstadoCivil) throws Exception {
        return tmeDAO.delete(tmidEstadoCivil);
    }

    public Integer getRowCount() throws Exception {
        return tmeDAO.getRowCount();
    }
}
