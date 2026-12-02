package view.printer;

import entity.ResourceStatDTO;

import java.util.List;

/**
 * 目标接口的控制台实现（原打印逻辑平移）
 */
public class ConsoleReportPrinter implements ReportPrinter {
    @Override
    public void print(List<ResourceStatDTO> list){
        if (list == null || list.isEmpty()){
            System.out.println("（暂无数据）");
            return;
        }
        for (ResourceStatDTO d : list){
            System.out.println(d);
        }
    }
}