package repository;

import dao.MaterialDAO;
import dao.MaterialDAOImpl;

public class MaterialRepository {

    private final MaterialDAO dao;

    public MaterialRepository() {
        dao = new MaterialDAOImpl();
    }

    public MaterialDAO getDao() {
        return dao;
    }
}