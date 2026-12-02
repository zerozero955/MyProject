package dao;


import entity.CampusResource;
import java.util.List;

/**
 * 资源DAO接口
 */
public interface ResourceDao {

    List<CampusResource> loadAll();

    void saveAll(List<CampusResource> list);
}
