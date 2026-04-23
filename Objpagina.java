public class Objpagina {
    private String url;
    private String titulo;
    private String fechaAcceso;
    
    public Objpagina() {
    }

    public Objpagina(String fechaAcceso, String titulo, String url) {
        this.fechaAcceso = fechaAcceso;
        this.titulo = titulo;
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFechaAcceso() {
        return fechaAcceso;
    }

    public void setFechaAcceso(String fechaAcceso) {
        this.fechaAcceso = fechaAcceso;
    }


}
