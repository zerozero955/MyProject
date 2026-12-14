package dao;

import entity.User;

import java.util.List;
import java.util.Optional;

/**
 * 用户 DAO 接口：方法签名与改造前的具体类保持一致，
 * 这样 Service 一行都不用改（任务书要求：Service 不动）
 *
 * <p>所属层：数据访问层（Dao）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public interface UserDao {

    List<User> loadAll();

    void saveAll(List<User> users);

    Optional<User> findByUsername(String username, List<User> all);
}
