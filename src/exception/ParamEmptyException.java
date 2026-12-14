package exception;

import common.BusinessException;

/** 参数为空 / 不合法
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ParamEmptyException extends BusinessException {
    public ParamEmptyException() {
        super("必填参数不能为空");
    }
    public ParamEmptyException(String message) {
        super(message);
    }
}
