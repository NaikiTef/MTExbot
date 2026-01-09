package tmDataAccess;

import java.util.List;

public interface tmIDAO<T> {

    public T readBy(Integer id)          throws Exception;
    public List<T> readAll()             throws Exception;
    public boolean create(T entity)      throws Exception;
    public boolean update(T entity)      throws Exception;
    public boolean delete(int id)    throws Exception;
    public Integer getRowCount()            throws Exception;
}