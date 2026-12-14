package exception;

import common.BusinessException;

/** 密码错误
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class PasswordErrorException extends BusinessException {
    public PasswordErrorException() {
        super("密码错误，请重新输入");
    }
    public PasswordErrorException(String message) {
        super(message);
    }
}

