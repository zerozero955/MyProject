package dao;

import dao.db.DBResourceDao;
import dao.db.DBUserDao;
import dao.file.FileReserveRecordDao;
import dao.file.FileResourceDao;
import dao.file.FileUserDao;
import utils.ConfigUtil;

/**
 * DAO 简单工厂：按 storageType 生产实现类
 * file -> FileXxxDao；db -> DBXxxDao；其它 -> 降级 file
 *
 * <p>所属层：数据访问层（Dao）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class DaoFactory {
    private DaoFactory(){
    }

    private static boolean isDb() {
        return "db".equals(ConfigUtil.getStorageType());
    }

    public static UserDao getUserDao(){
        return isDb() ? DBUserDao.getInstance() : FileUserDao.getInstance();
    }

    public static ResourceDao getResourceDao(){
        return isDb() ? DBResourceDao.getInstance() : FileResourceDao.getInstance();
    }

    public static ReserveRecordDao getReserveRecordDao(){
        return FileReserveRecordDao.getInstance();     // 预约表暂不做 DB 版（可选拓展）
    }

    public static OperationLogDao getOperationLogDao() {
        return OperationLogDao.getInstance();          // 日志仍走文件
    }

}
