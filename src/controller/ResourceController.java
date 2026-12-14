package controller;

import common.LogAspect;
import common.Result;
import entity.CampusResource;
import entity.User;
import service.ReserveRecordService;
import service.ResourceService;

import java.util.List;

/**
 * 资源控制器：只做参数透传与异常转换，权限与校验全部在 ResourceService
 *
 * <p>所属层：控制层（Controller）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ResourceController {

    private final ResourceService resourceService = ResourceService.getInstance();
    private final ReserveRecordService reserveService = ReserveRecordService.getInstance();

    public Result<CampusResource> add(String name, String type, String location,
                                      String desc, User operator) {
        return (Result<CampusResource>) LogAspect.invoke(resourceService, "add",
                new Class<?>[]{String.class, String.class, String.class, String.class, User.class},
                new Object[]{name, type, location, desc, operator}, operator.getUsername());
    }

    public Result<CampusResource> update(String id, String name, String location,
                                         String status, User operator) {
        return (Result<CampusResource>) LogAspect.invoke(resourceService, "update",
                new Class<?>[]{String.class, String.class, String.class, String.class, User.class},
                new Object[]{id, name, location, status, operator}, operator.getUsername());
    }

    public Result<Void> delete(String id, User operator) {
        if (isEmpty(id)) {
            return Result.fail("资源 ID 不能为空");
        }
        // 禁止删除的规则已下沉到 ResourceService，控制器只负责转发
        return (Result<Void>) LogAspect.invoke(resourceService, "delete",
                new Class<?>[]{String.class, User.class},
                new Object[]{id.trim(), operator}, operator.getUsername());
    }


    public Result<List<CampusResource>> queryAll(User operator){
        return resourceService.queryAll(operator);
    }

    /** 任务8：按名称模糊查询资源（控制层只转发） */
    public Result<List<CampusResource>> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Result.fail("查询关键词不能为空");
        }
        return resourceService.searchByName(keyword.trim());
    }

    public Result<List<CampusResource>> queryAvailable() {
        return resourceService.queryAvailable();
    }

    private boolean isEmpty(String s){
        return s == null || s.trim().isEmpty();
    }

}