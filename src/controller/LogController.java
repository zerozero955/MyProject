package controller;

import common.Result;
import dao.DaoFactory;
import entity.OperationLogRecord;
import entity.User;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 日志控制器：把"查日志"从 View 里挪出来，满足任务13 的「View 禁止直接调用 Dao」
 * 只做权限判断 + Stream 排序/筛选，写操作不在这里
 *
 * <p>所属层：控制层（Controller）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class LogController {

    /** 全部操作日志，按操作时间倒序 */
    public Result<List<OperationLogRecord>> queryAll(User operator) {
        if (!isAdmin(operator)) {
            return Result.fail("仅管理员可查看操作日志");
        }
        List<OperationLogRecord> list = DaoFactory.getOperationLogDao().findAll().stream()
                .sorted(Comparator.comparing(OperationLogRecord::getOperateTime).reversed())
                .collect(Collectors.toList());
        return Result.success("共 " + list.size() + " 条操作日志", list);
    }

    /** 按用户名筛选，仍按时间倒序 */
    public Result<List<OperationLogRecord>> queryByUser(String username, User operator) {
        if (!isAdmin(operator)) {
            return Result.fail("仅管理员可查看操作日志");
        }
        if (username == null || username.trim().isEmpty()) {
            return Result.fail("用户名不能为空");
        }
        String name = username.trim();
        List<OperationLogRecord> list = DaoFactory.getOperationLogDao().findAll().stream()
                .filter(l -> name.equals(l.getUsername()))
                .sorted(Comparator.comparing(OperationLogRecord::getOperateTime).reversed())
                .collect(Collectors.toList());
        return Result.success("共 " + list.size() + " 条操作日志", list);
    }

    private boolean isAdmin(User user) {
        return user != null && "admin".equals(user.getRole());
    }
}
