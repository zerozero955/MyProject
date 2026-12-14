package dao;


import entity.ReserveRecord;
import java.util.List;

/**
 * 预约DAO接口
 *
 * <p>所属层：数据访问层（Dao）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */


public interface ReserveRecordDao {

    List<ReserveRecord> loadAll();


    void saveAll(List<ReserveRecord> list);

}
