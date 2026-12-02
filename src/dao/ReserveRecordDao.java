package dao;


import entity.ReserveRecord;
import java.util.List;

/**
 * 预约DAO接口
 */


public interface ReserveRecordDao {

    List<ReserveRecord> loadAll();


    void saveAll(List<ReserveRecord> list);

}
