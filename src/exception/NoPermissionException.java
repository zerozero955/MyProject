package exception;

import common.BusinessException;

/** 权限不足：越权操作统一用这个异常
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */

public class NoPermissionException extends BusinessException {

    public NoPermissionException(){
        super("权限不足,该权限仅管理员可执行");
    }

    public NoPermissionException(String message){
        super(message);
    }
}
