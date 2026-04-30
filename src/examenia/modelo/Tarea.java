
package examenia.modelo;

public class Tarea {
    private String codigo;
    private String titulo;
    private String curso;
    private String fechaEntrega;
    private String estado;

    public Tarea(String codigo, String titulo, String curso, String fechaEntrega, String estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.curso = curso;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;
    } 
    
    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getCurso() { return curso; }
    public String getFechaEntrega() { return fechaEntrega; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
