package dao;


import entity.CampusResource;
import java.util.List;

/**
 * 资源DAO接口
 *
 * <p>所属层：数据访问层（Dao）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public interface ResourceDao {

    List<CampusResource> loadAll();

    void saveAll(List<CampusResource> list);
}
