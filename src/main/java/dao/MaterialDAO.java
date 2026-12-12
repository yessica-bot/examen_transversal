package dao;

import model.MaterialBibliografico;
import java.util.List;

public interface MaterialDAO {

    boolean insertar(MaterialBibliografico material);

    boolean actualizar(MaterialBibliografico material);

    boolean eliminar(long id);

    List<MaterialBibliografico> obtenerTodos();

    MaterialBibliografico buscarPorCodigo(String codigo);

    List<MaterialBibliografico> buscarPorCodigo(String codigo,
                                                String tipo);
}