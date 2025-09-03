package preparcialDiagrama;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Post {
    private long id;
    private String titulo;
    private String contenido;
    private String fechaCreacion;
    private Categoria categoria;

    public Post(long id, String titulo, String contenido, String fechaCreacion, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.fechaCreacion = fechaCreacion;
        this.categoria = categoria;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", contenido='" + contenido + '\'' +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                ", Categoria='" + categoria.getNombre() + '\'' +
                '}';
    }
}
