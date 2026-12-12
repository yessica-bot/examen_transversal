package model;

public abstract class MaterialBibliografico implements Mostrable {

    private long id;
    private String codigo;
    private String titulo;

    public MaterialBibliografico() {
    }

    public MaterialBibliografico(long id, String codigo, String titulo) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}