package model;

public class Revista extends MaterialBibliografico {

    private int numeroEdicion;

    public Revista() {
    }

    public Revista(long id, String codigo, String titulo, int numeroEdicion) {
        super(id, codigo, titulo);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String obtenerResultado() {
        return "Edición " + numeroEdicion;
    }
}