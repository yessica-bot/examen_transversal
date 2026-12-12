package model;

public class Libro extends MaterialBibliografico {

    private int paginas;

    public Libro() {
    }

    public Libro(long id, String codigo, String titulo, int paginas) {
        super(id, codigo, titulo);
        this.paginas = paginas;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    @Override
    public String obtenerResultado() {
        return paginas + " páginas";
    }
}