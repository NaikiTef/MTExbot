package tmDataAccess.tmDTO;

public class tmSexoCatalogoDTO {
    private Integer tmidCatalogo;
    private Integer tmidCatalogoTipo;
    private String tmNombre;
    private String tmDescripcion;
    private String tmEstado;
    private String tmFechaCreacion;
    private String tmFechaModificacion;

    public String getTmEstado() {
        return tmEstado;
    }

    public tmSexoCatalogoDTO(Integer tmidCatalogo, Integer tmidCatalogoTipo, String tmNombre, String tmDescripcion,
            String tmEstado, String tmFechaCreacion, String tmFechaModificacion) {
        this.tmidCatalogo = tmidCatalogo;
        this.tmidCatalogoTipo = tmidCatalogoTipo;
        this.tmNombre = tmNombre;
        this.tmDescripcion = tmDescripcion;
        this.tmEstado = tmEstado;
        this.tmFechaCreacion = tmFechaCreacion;
        this.tmFechaModificacion = tmFechaModificacion;
    }

    public void setTmEstado(String tmEstado) {
        this.tmEstado = tmEstado;
    }

    public String getTmFechaCreacion() {
        return tmFechaCreacion;
    }

    public void setTmFechaCreacion(String tmFechaCreacion) {
        this.tmFechaCreacion = tmFechaCreacion;
    }

    public String getTmFechaModificacion() {
        return tmFechaModificacion;
    }

    public void setTmFechaModificacion(String tmFechaModificacion) {
        this.tmFechaModificacion = tmFechaModificacion;
    }

    public tmSexoCatalogoDTO() {}

    public Integer getTmidCatalogo() {
        return tmidCatalogo;
    }
    public void setTmidCatalogo(Integer tmidCatalogo) {
        this.tmidCatalogo = tmidCatalogo;
    }
    public Integer getTmidCatalogoTipo() {
        return tmidCatalogoTipo;
    }
    public void setTmidCatalogoTipo(Integer tmidCatalogoTipo) {
        this.tmidCatalogoTipo = tmidCatalogoTipo;
    }
    public String getTmNombre() {
        return tmNombre;
    }
    public void setTmNombre(String tmNombre) {
        this.tmNombre = tmNombre;
    }
    public String getTmDescripcion() {
        return tmDescripcion;
    }
    public void setTmDescripcion(String tmDescripcion) {
        this.tmDescripcion = tmDescripcion;
    }

    @Override
    public String toString() {
        return getClass().getName()
                + "\n tmidCatalogo        " + getTmidCatalogo()
                + "\n tmidCatalogoTipo    " + getTmidCatalogoTipo()
                + "\n tmNombre            " + getTmNombre()
                + "\n tmDescripcion       " + getTmDescripcion()
                + "\n tmEstado            " + getTmEstado()
                + "\n tmFechaCreacion     " + getTmFechaCreacion()
                + "\n tmFechaModificacion " + getTmFechaModificacion();
    }
}
