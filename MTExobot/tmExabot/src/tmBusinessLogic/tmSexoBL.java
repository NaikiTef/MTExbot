package tmBusinessLogic;

import java.util.List;

import tmDataAccess.tmSexo_DAO;
import tmDataAccess.tmDTO.tmSexoCatalogoDTO;
import tmDataAccess.tmDTO.tmSexoDTO;

public class tmSexoBL {
    private tmSexoCatalogoDTO tmsexo;
    private tmSexo_DAO tmsDAO = new tmSexo_DAO();

    public tmSexoBL() {}

    public List<tmSexoCatalogoDTO> getAll() throws Exception {
        List<tmSexoCatalogoDTO> tmlst = tmsDAO.readAll();
        for (tmSexoCatalogoDTO tms : tmlst) {
            tms.setTmNombre(tms.getTmNombre() != null ? tms.getTmNombre().toUpperCase() : null);
        }
        return tmlst;
    }

    public tmSexoCatalogoDTO getBy(int tmidSexo) throws Exception {
        tmsexo = tmsDAO.readBy(tmidSexo);
        return tmsexo;
    }

    public boolean add(tmSexoCatalogoDTO tmsexoDTO) throws Exception {
        return tmsDAO.create(tmsexoDTO);
    }

    public boolean update(tmSexoCatalogoDTO tmsexoCatalogoDTO) throws Exception {
        return tmsDAO.update(tmsexoCatalogoDTO);
    }

    public boolean delete(int tmidSexo) throws Exception {
        return tmsDAO.delete(tmidSexo);
    }

    public Integer getRowCount() throws Exception {
        return tmsDAO.getRowCount();
    }
    
}