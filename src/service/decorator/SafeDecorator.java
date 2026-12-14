package service.decorator;

import common.Result;
import entity.ReserveRecord;
import entity.ResourceStatDTO;
import entity.User;
import service.ReserveQueryService;

import java.util.List;

/**
 * 装饰器2：统一异常兜底，控制器不用再写 try-catch
 *
 * <p>所属层：业务增强层（装饰器）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class SafeDecorator implements ReserveQueryService {

    private final ReserveQueryService target;

    public SafeDecorator(ReserveQueryService target) {
        this.target = target;
    }

    @Override
    public Result<List<ResourceStatDTO>> statByResource() {
        try {
            return target.statByResource();
        } catch (Exception e) {
            return Result.fail("统计失败，请稍后再试");
        }
    }

    @Override
    public Result<List<ResourceStatDTO>> topN(int n) {
        try {
            return target.topN(n);
        } catch (Exception e) {
            return Result.fail("排行计算失败，请稍后再试");
        }
    }

    @Override
    public Result<List<ReserveRecord>> listAll(User admin) {
        try {
            return target.listAll(admin);
        } catch (Exception e) {
            return Result.fail("查询失败，请稍后再试");
        }
    }

}
