package service;

/**
 * 预约引用查询能力。
 *
 * <p>职责：只回答"某个资源是否存在已通过的预约"，用于资源删除前的跨模块校验。</p>
 * <p>设计意图：ResourceService 依赖本接口而不是 ReserveRecordService 具体类，
 * 避免两个 Service 之间形成循环依赖（DIP 的最小实践）。</p>
 *
 * <p>所属层：业务逻辑层（Service）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public interface ReserveReferenceQuery {

    /**
     * 判断资源是否被"已通过"的预约占用。
     *
     * @param resourceId 资源编号
     * @return true 表示存在已通过的预约，资源不可删除
     */
    boolean isReferencedByReserve(String resourceId);
}
