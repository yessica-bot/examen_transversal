package dao;

import conexion.ConexionBD;
import model.Libro;
import model.MaterialBibliografico;
import model.Revista;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialDAOImpl implements MaterialDAO {

    @Override
    public boolean insertar(MaterialBibliografico material) {

        String sql = "INSERT INTO material_bibliografico " +
                "(codigo, titulo, tipo, paginas, numero_edicion) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, material.getCodigo());
            ps.setString(2, material.getTitulo());

            if (material instanceof Libro) {

                Libro libro = (Libro) material;

                ps.setString(3, "Libro");
                ps.setInt(4, libro.getPaginas());
                ps.setNull(5, Types.INTEGER);

            } else if (material instanceof Revista) {

                Revista revista = (Revista) material;

                ps.setString(3, "Revista");
                ps.setNull(4, Types.INTEGER);
                ps.setInt(5, revista.getNumeroEdicion());
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean actualizar(MaterialBibliografico material) {

        String sql = "UPDATE material_bibliografico " +
                "SET codigo=?, titulo=?, tipo=?, paginas=?, numero_edicion=? " +
                "WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, material.getCodigo());
            ps.setString(2, material.getTitulo());

            if (material instanceof Libro) {

                Libro libro = (Libro) material;

                ps.setString(3, "Libro");
                ps.setInt(4, libro.getPaginas());
                ps.setNull(5, Types.INTEGER);

            } else {

                Revista revista = (Revista) material;

                ps.setString(3, "Revista");
                ps.setNull(4, Types.INTEGER);
                ps.setInt(5, revista.getNumeroEdicion());
            }

            ps.setLong(6, material.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean eliminar(long id) {

        String sql = "DELETE FROM material_bibliografico WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<MaterialBibliografico> obtenerTodos() {

        List<MaterialBibliografico> lista = new ArrayList<>();

        String sql = "SELECT * FROM material_bibliografico";

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("BASE: " + con.getCatalog());

            while (rs.next()) {

                System.out.println(
                        "Registro encontrado: "
                                + rs.getString("codigo")
                );

                String tipo = rs.getString("tipo");

                if (tipo.equalsIgnoreCase("LIBRO")
                        || tipo.equalsIgnoreCase("Libro")) {

                    Libro libro = new Libro();

                    libro.setId(rs.getLong("id"));
                    libro.setCodigo(rs.getString("codigo"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setPaginas(rs.getInt("paginas"));

                    lista.add(libro);

                } else {

                    Revista revista = new Revista();

                    revista.setId(rs.getLong("id"));
                    revista.setCodigo(rs.getString("codigo"));
                    revista.setTitulo(rs.getString("titulo"));
                    revista.setNumeroEdicion(
                            rs.getInt("numero_edicion"));

                    lista.add(revista);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;
    }

    @Override
    public MaterialBibliografico buscarPorCodigo(String codigo) {

        String sql =
                "SELECT * FROM material_bibliografico WHERE codigo = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String tipo = rs.getString("tipo");

                if (tipo.equals("Libro")) {

                    Libro libro = new Libro();

                    libro.setId(rs.getLong("id"));
                    libro.setCodigo(rs.getString("codigo"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setPaginas(rs.getInt("paginas"));

                    return libro;

                } else {

                    Revista revista = new Revista();

                    revista.setId(rs.getLong("id"));
                    revista.setCodigo(rs.getString("codigo"));
                    revista.setTitulo(rs.getString("titulo"));
                    revista.setNumeroEdicion(
                            rs.getInt("numero_edicion"));

                    return revista;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<MaterialBibliografico> buscarPorCodigo(String codigo, String tipo) {

        List<MaterialBibliografico> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM material_bibliografico " +
                        "WHERE codigo LIKE ? AND tipo = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + codigo + "%");
            ps.setString(2, tipo);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                if (tipo.equals("Libro")) {

                    Libro libro = new Libro();

                    libro.setId(rs.getLong("id"));
                    libro.setCodigo(rs.getString("codigo"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setPaginas(rs.getInt("paginas"));

                    lista.add(libro);

                } else {

                    Revista revista = new Revista();

                    revista.setId(rs.getLong("id"));
                    revista.setCodigo(rs.getString("codigo"));
                    revista.setTitulo(rs.getString("titulo"));
                    revista.setNumeroEdicion(
                            rs.getInt("numero_edicion"));

                    lista.add(revista);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}