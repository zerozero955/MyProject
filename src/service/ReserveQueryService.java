package service;

import common.Result;
import entity.ReserveRecord;
import entity.ResourceStatDTO;
import entity.User;

import java.util.List;

/**
 * 查询能力接口：装饰器与被装饰者实现同一接口
 * 只抽统计与查询三个方法，够用即可（不追求接口的完美粒度）
 *
 * <p>所属层：业务逻辑层（Service）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public interface ReserveQueryService{
    Result<List<ResourceStatDTO>> statByResource();
    Result<List<ResourceStatDTO>> topN(int n);
    Result<List<ReserveRecord>> listAll(User admin);
}