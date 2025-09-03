package preparcialDiagrama;

public class Comentario {
    private long id;
    private String contenido;
    private String fecha;

    public Comentario(long id, String contenido, String fecha) {
        this.id = id;
        this.contenido = contenido;
        this.fecha = fecha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}
