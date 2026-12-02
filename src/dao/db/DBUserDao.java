package dao.db;

import common.BusinessException;
import dao.UserDao;
import entity.User;
import utils.ConfigUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 数据库版用户 DAO（JDBC 实现，加分项）
 * 为了少写辅助类，连接直接在这里取，没有抽 JdbcUtil
 */
public class DBUserDao implements UserDao {

    private static final DBUserDao INSTANCE = new DBUserDao();

    public static DBUserDao getInstance() {
        return INSTANCE;
    }

    private DBUserDao(){}

    private Connection getConn() throws Exception {
        Class.forName(ConfigUtil.get("db.driver", "com.mysql.cj.jdbc.Driver"));
        return DriverManager.getConnection(ConfigUtil.get("db.url", ""),
                ConfigUtil.get("db.user", "root"), ConfigUtil.get("db.password", ""));
    }

    @Override
    public List<User> loadAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT username, password, role, register_time FROM `user`";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("register_time");
                list.add(new User(rs.getString("username"), rs.getString("password"),
                        rs.getString("role"), ts == null ? null : ts.toLocalDateTime()));
            }
        } catch (Exception e) {
            throw new BusinessException("数据库读取用户失败，请检查配置");
        }
        return list;
    }

    @Override
    public void saveAll(List<User> users) {
        String sql = "REPLACE INTO `user`(username, password, role, register_time) VALUES(?,?,?,?)";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (User u : users) {
                ps.setString(1, u.getUsername());
                ps.setString(2, u.getPassword());
                ps.setString(3, u.getRole());
                ps.setTimestamp(4, u.getRegisterTime() == null
                        ? null : Timestamp.valueOf(u.getRegisterTime()));
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (Exception e) {
            throw new BusinessException("数据库保存用户失败");
        }
    }

    @Override
    public void append(User user, List<User> all) {
        saveAll(all);
    }

    @Override
    public Optional<User> findByUsername(String username, List<User> all) {
        String sql = "SELECT username, password, role, register_time FROM `user` WHERE username=?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Timestamp ts = rs.getTimestamp("register_time");
                    return Optional.of(new User(rs.getString("username"),
                            rs.getString("password"), rs.getString("role"),
                            ts == null ? null : ts.toLocalDateTime()));
                }
            }
        } catch (Exception e) {
            throw new BusinessException("数据库查询用户失败");
        }
        return Optional.empty();
    }


}
