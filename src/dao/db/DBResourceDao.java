package dao.db;

import common.BusinessException;
import dao.ResourceDao;
import entity.CampusResource;
import enums.ResourceStatus;
import utils.ConfigUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 数据库版资源 DAO（JDBC 实现，加分项）
 *
 * <p>所属层：数据访问层（数据库实现）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class DBResourceDao implements ResourceDao {

    private static final DBResourceDao INSTANCE = new DBResourceDao();

    public static DBResourceDao getInstance() {
        return INSTANCE;
    }

    private DBResourceDao() {
    }

    private Connection getConn() throws Exception {
        Class.forName(ConfigUtil.get("db.driver", "com.mysql.cj.jdbc.Driver"));
        return DriverManager.getConnection(ConfigUtil.get("db.url", ""),
                ConfigUtil.get("db.user", "root"), ConfigUtil.get("db.password", ""));
    }

    @Override
    public List<CampusResource> loadAll() {
        List<CampusResource> list = new ArrayList<>();
        String sql = "SELECT id, name, type, status, location, description FROM resource";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new CampusResource(rs.getString("id"), rs.getString("name"),
                        rs.getString("type"), ResourceStatus.valueOf(rs.getString("status")),
                        rs.getString("location"), rs.getString("description")));
            }
        } catch (Exception e) {
            throw new BusinessException("数据库读取资源失败，请检查配置");
        }
        return list;
    }

    @Override
    public void saveAll(List<CampusResource> resources) {
        String sql = "REPLACE INTO resource(id, name, type, status, location, description) "
                + "VALUES(?,?,?,?,?,?)";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (CampusResource r : resources) {
                ps.setString(1, r.getId());
                ps.setString(2, r.getName());
                ps.setString(3, r.getType());
                ps.setString(4, r.getStatus().name());
                ps.setString(5, r.getLocation());
                ps.setString(6, r.getDescription());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (Exception e) {
            throw new BusinessException("数据库保存资源失败");
        }
    }

}
