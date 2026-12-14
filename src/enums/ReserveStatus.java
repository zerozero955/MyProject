package enums;

/**
 * 预约状态：PENDING 待审核 / PASS 已通过 / REJECT 已驳回 / CANCEL 已取消
 *
 * <p>所属层：枚举层（Model）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */

public enum ReserveStatus {
    PENDING("待审核"),
    PASS("已通过"),
    REJECT("已驳回"),
    CANCEL("已取消");

    private final String desc;
    ReserveStatus(String desc){
        this.desc = desc;
    }
    public String getDesc(){
        return desc;

    }
}
