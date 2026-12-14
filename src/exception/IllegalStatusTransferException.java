package exception;

import common.BusinessException;

/** 预约状态非法变更
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class IllegalStatusTransferException extends BusinessException {
    public IllegalStatusTransferException(String message) {
        super(message);
    }
}
