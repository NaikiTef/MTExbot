package tmDataAccess.tmDTO;

public class tmSexoDTO {
    private Integer tmidSexo;
    private String  tmnombre;
    private String tmestado;
    private String tmfechaRegistro;
    private String tmfechaActualizacion;

    public tmSexoDTO() {}

    public tmSexoDTO(String tmnombre){
        this.tmnombre = tmnombre;
    }

    public tmSexoDTO(Integer tmidSexo, String tmnombre, String tmestado, String tmfechaRegistro, String tmfechaActualizacion){
        this.tmidSexo = tmidSexo;
        this.tmnombre = tmnombre;
        this.tmestado = tmestado;
        this.tmfechaRegistro = tmfechaRegistro;
        this.tmfechaActualizacion = tmfechaActualizacion;
    }

    public Integer getTmidSexo() {
        return tmidSexo;
    }
    public void setTmidSexo(Integer tmidSexo) {
        this.tmidSexo = tmidSexo;
    }
    public String getTmnombre() {
        return tmnombre;
    }
    public void setTmnombre(String tmnombre) {
        this.tmnombre = tmnombre;
    }
    public String getTmestado() {
        return tmestado;
    }
    public void setTmestado(String tmestado) {
        this.tmestado = tmestado;
    }
    public String getTmfechaRegistro() {
        return tmfechaRegistro;
    }
    public void setTmfechaRegistro(String tmfechaRegistro) {
        this.tmfechaRegistro = tmfechaRegistro;
    }
    public String getTmfechaActualizacion() {
        return tmfechaActualizacion;
    }
    public void setTmfechaActualizacion(String tmfechaActualizacion) {
        this.tmfechaActualizacion = tmfechaActualizacion;
    }

    @Override
    public String toString() {
        return getClass().getName()
                + "\n tmidSexo   " + getTmidSexo()
                + "\n tmnombre  " + getTmnombre()
                + "\n tmestado  " + getTmestado()
                + "\n tmfechaRegistro  " + getTmfechaRegistro()
                + "\n tmfechaActualizacion  " + getTmfechaActualizacion();
    }

}
