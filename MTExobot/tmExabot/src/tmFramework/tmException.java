package tmFramework;

public class tmException extends Exception {

    public tmException(String e, String clase, String metodo) {
        //grabar el log
        System.out.println("[ERROR APP --> LOG]" + clase + " : " + e);
    }

    @Override
    public String getMessage() {
        return "No sea sapito....";
    }

}
