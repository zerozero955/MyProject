package common;


/**
 * 业务异常父类：继承时运行异常
 * 区分业务异常和系统异常，方便统一处理
 *
 * <p>所属层：公共层（Model）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause){
        super(message, cause);
    }
}
