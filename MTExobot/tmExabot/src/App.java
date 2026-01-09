import tmDataAccess.tmDTO.tmPersonaTipoDTO;
import tmBusinessLogic.tmSexoBL;
import tmDataAccess.tmEstadoCivil_DAO;
import tmDataAccess.tmSexo_DAO;
import tmDataAccess.tmDTO.tmSexoCatalogoDTO;
import tmUserInterface.tmFrom.tmSplashScreenForm;
import tmDataAccess.tmDTO.tmEstadoCivilCatalogoDTO;
import tmDataAccess.tmDTO.tmPersonaTipoDTO;
import tmBusinessLogic.tmSexoBL;
import tmBusinessLogic.tmEstadoCivilBL;
import tmBusinessLogic.tmPersonaTipoBL;
import tmDataAccess.tmDTO.tmEstadoCivilCatalogoDTO;
import tmDataAccess.tmDTO.tmPersonaTipoDTO;
import tmBusinessLogic.tmSexoBL;
import tmDataAccess.tmEstadoCivil_DAO;
import tmDataAccess.tmSexo_DAO;
import tmDataAccess.tmDTO.tmSexoCatalogoDTO;
import tmUserInterface.tmFrom.tmSplashScreenForm;
import tmBusinessLogic.tmEstadoCivilBL;
import tmBusinessLogic.tmPersonaTipoBL;
import tmUserInterface.tmFrom.tmMainForm;

public class App {
    public static void main(String[] args) throws Exception {

        tmSplashScreenForm.show();
        tmMainForm tmfrmMain = new tmMainForm("ExoBot");
        //testing DAO classes
        /*
        try{
            tmSexo_DAO tmsDao = new tmSexo_DAO();
            for(tmSexoCatalogoDTO tms : tmsDao.readAll()){
                System.out.println(tms);
            }
            System.out.println("--------------------");
            tmEstadoCivil_DAO tmeDao = new tmEstadoCivil_DAO();
            for(tmEstadoCivilCatalogoDTO tme : tmeDao.readAll()){
                System.out.println(tme);
            }
            
            System.out.println("--------------------");
            for(tmPersonaTipoDTO tmpt : new tmDataAccess.tmPersonaTipo_DAO().readAll()){
                System.out.println(tmpt);
            }
        }catch(Exception e){
            System.out.println(e.toString());
        }
         */

        //testing BL classes
        try{
            tmSexoBL tmsBL = new tmSexoBL();
            for (tmSexoCatalogoDTO tms : tmsBL.getAll()) {
                System.out.println(tms);
            }

            System.out.println("--------------------");
            tmEstadoCivilBL tmeBL = new tmEstadoCivilBL();
            for (tmEstadoCivilCatalogoDTO tme : tmeBL.getAll()) {
                System.out.println(tme);
            }

            System.out.println("--------------------");
            tmPersonaTipoBL tmpBL = new tmPersonaTipoBL();
            for (tmPersonaTipoDTO tmp : tmpBL.getAll()) {
                System.out.println(tmp);
            }

        }catch(Exception e){
            System.out.println(e.toString());
        }
    }
}
