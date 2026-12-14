package exception;

import common.BusinessException;

/**资源不存在
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(){
        super("未找到对应资源，请确认资源编号");
    }

    public ResourceNotFoundException(String message){
        super(message);
    }
}
