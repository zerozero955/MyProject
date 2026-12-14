package exception;

import common.BusinessException;

/** 用户不存在：登录/查询时账号查不到
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class UserNotFoundException extends BusinessException {
    public UserNotFoundException() {
        super("该用户不存在，请确认账号后重试");
    }
    public UserNotFoundException(String message) {
        super(message);
    }
}
