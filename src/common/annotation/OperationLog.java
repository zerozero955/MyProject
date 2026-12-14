package common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 操作日志注解。
 *
 * <p>职责：标注在需要自动记录日志的业务方法上，LogAspect 在运行时通过反射读取 value()。</p>
 * <p>保留策略必须是 RUNTIME，否则反射读不到；纯 JDK 实现，不引 Spring / AspectJ。</p>
 *
 * <p>所属层：公共层（注解）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface OperationLog {

    /** 操作描述，如"提交预约申请""审核预约通过" */
    String value();
}
