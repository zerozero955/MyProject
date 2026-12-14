package exception;

import common.BusinessException;

/** 资源被占用 / 已停用，不可预约
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ResourceOccupiedException extends BusinessException {
    public ResourceOccupiedException(String message) {
        super(message);
    }
}
