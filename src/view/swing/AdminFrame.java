package view.swing;

import common.Result;
import controller.ReserveController;
import controller.ResourceController;
import entity.CampusResource;
import entity.ReserveRecord;
import entity.ResourceStatDTO;
import entity.User;
import java.util.List;

import javax.swing.*;
import java.awt.*;

/**
 * 管理员窗口：左边按钮、右边文本区展示结果
 * 所有数据都来自 Controller 返回的 Result，界面不做任何筛选与判断
 *
 * <p>所属层：视图层（Swing 拓展）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class AdminFrame extends JFrame{

    private final User operator;
    private final ResourceController resourceController = new ResourceController();
    private final ReserveController reserveController = new ReserveController();
    private final JTextArea output = new JTextArea(20, 60);

    public AdminFrame(User operator) {
        super("管理员 - " + operator.getUsername());
        this.operator = operator;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel left = new JPanel(new GridLayout(7, 1, 6, 6));
        left.add(button("查看全部资源", this::showResources));
        left.add(button("查看全部预约", this::showReserves));
        left.add(button("查看待审核预约", this::showPending));
        left.add(button("审核通过（输入编号）", this::doPass));
        left.add(button("审核驳回（输入编号）", this::doReject));
        left.add(button("资源预约统计", this::showStats));
        left.add(button("刷新", this::clear));

        output.setEditable(false);
        add(left, BorderLayout.WEST);
        add(new JScrollPane(output), BorderLayout.CENTER);

        setSize(860, 480);
        setLocationRelativeTo(null);
    }

    private JButton button(String text, Runnable action) {
        JButton btn = new JButton(text);
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private void clear() {
        output.setText("");
    }

    private void showResources() {
        Result<List<CampusResource>> r = resourceController.queryAll(operator);
        output.setText(join(r));
    }

    private void showReserves() {
        Result<List<ReserveRecord>> r = reserveController.all(operator);
        output.setText(join(r));
    }

    private void showPending() {
        Result<List<ReserveRecord>> r = reserveController.pending(operator);
        output.setText(join(r));
    }

    private void doPass() {
        String id = JOptionPane.showInputDialog(this, "请输入预约编号：");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        Result<ReserveRecord> r = reserveController.auditPass(id.trim(), operator);
        output.setText(r.getMsg());
    }

    private void doReject() {
        String id = JOptionPane.showInputDialog(this, "请输入预约编号：");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        String reason = JOptionPane.showInputDialog(this, "请输入驳回原因：");
        Result<ReserveRecord> r = reserveController.auditReject(id.trim(), reason, operator);
        output.setText(r.getMsg());
    }

    private void showStats() {
        Result<List<ResourceStatDTO>> r = reserveController.statByResource();
        output.setText(join(r));
    }

    private String join(Result<?> result) {
        if (result == null || !result.isSuccess()) {
            return result == null ? "操作无响应" : result.getMsg();
        }
        Object data = result.getData();
        if (!(data instanceof List)) {
            return result.getMsg() + "\n" + data;
        }
        StringBuilder sb = new StringBuilder(result.getMsg()).append("\n");
        for (Object o : (List<?>) data) {
            sb.append(o).append("\n");
        }
        return sb.toString();
    }

}
