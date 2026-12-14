package exception;

import common.BusinessException;

/** 无权审核：只有管理员可以审核预约
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class NoPermissionToAuditException extends BusinessException {
    public NoPermissionToAuditException() {
        super("越权操作：仅管理员可审核预约");
    }
}
