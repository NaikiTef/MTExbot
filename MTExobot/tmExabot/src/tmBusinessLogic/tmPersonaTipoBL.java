package tmBusinessLogic;

import java.util.List;

import tmDataAccess.tmPersonaTipo_DAO;
import tmDataAccess.tmDTO.tmPersonaTipoDTO;

public class tmPersonaTipoBL {
    private tmPersonaTipoDTO tmPersonaTipo;
    private tmPersonaTipo_DAO tmpDAO = new tmPersonaTipo_DAO();

    public tmPersonaTipoBL() {}

    public List<tmPersonaTipoDTO> getAll() throws Exception {
        List<tmPersonaTipoDTO> tmlst = tmpDAO.readAll();
        for (tmPersonaTipoDTO tmp : tmlst) {
            tmp.setTmNombre(tmp.getTmNombre() != null ? tmp.getTmNombre().toUpperCase() : null);
        }
        return tmlst;
    }

    public tmPersonaTipoDTO getById(int tmidPersonaTipo) throws Exception {
        tmPersonaTipo = tmpDAO.readBy(tmidPersonaTipo);
        return tmPersonaTipo;
    }

    public boolean create(tmPersonaTipoDTO tmPersonaTipoDTO) throws Exception {
        return tmpDAO.create(tmPersonaTipoDTO);
    }

    public boolean update(tmPersonaTipoDTO tmPersonaTipoDTO) throws Exception {
        return tmpDAO.update(tmPersonaTipoDTO);
    }

    public boolean delete(int tmidPersonaTipo) throws Exception {
        return tmpDAO.delete(tmidPersonaTipo);
    }

    public Integer getRowCount() throws Exception {
        return tmpDAO.getRowCount();
    }
}
