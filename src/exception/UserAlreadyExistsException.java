package exception;

import common.BusinessException;

/** 用户已存在：注册时用户名重复
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class UserAlreadyExistsException extends BusinessException {
    public UserAlreadyExistsException() {
        super("该用户名已被注册，请更换后重试");
    }
    public UserAlreadyExistsException(String message) {
        super(message);
    }

}
