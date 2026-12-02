package dao;

import entity.User;

import java.util.List;
import java.util.Optional;

/**
 * 用户 DAO 接口：方法签名与改造前的具体类保持一致，
 * 这样 Service 一行都不用改（任务书要求：Service 不动）
 */
public interface UserDao {

    List<User> loadAll();

    void saveAll(List<User> users);

    void append(User user, List<User> all);

    Optional<User> findByUsername(String username, List<User> all);
}
