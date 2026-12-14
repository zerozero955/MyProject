package exception;

import common.BusinessException;

/** 不可取消：状态不允许取消时抛出
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class CannotCancelException extends BusinessException {
    public CannotCancelException(String message) {
        super(message);
    }
}
