package view.swing;

import common.Result;
import controller.ReserveController;
import controller.ResourceController;
import entity.ReserveRecord;
import entity.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * 学生窗口：查可预约资源、提交预约、我的预约、取消预约
 *
 * <p>所属层：视图层（Swing 拓展）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class StudentFrame extends JFrame{

    private final User operator;
    private final ResourceController resourceController = new ResourceController();
    private final ReserveController reserveController = new ReserveController();
    private final JTextArea output = new JTextArea(20, 60);

    public StudentFrame(User operator) {
        super("学生 - " + operator.getUsername());
        this.operator = operator;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel left = new JPanel(new GridLayout(5, 1, 6, 6));
        left.add(button("查看可预约资源", this::showAvailable));
        left.add(button("提交预约", this::doSubmit));
        left.add(button("我的预约", this::showMine));
        left.add(button("取消预约", this::doCancel));
        left.add(button("清空", () -> output.setText("")));

        output.setEditable(false);
        add(left, BorderLayout.WEST);
        add(new JScrollPane(output), BorderLayout.CENTER);

        setSize(840, 460);
        setLocationRelativeTo(null);
    }

    private JButton button(String text, Runnable action) {
        JButton btn = new JButton(text);
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private void showAvailable() {
        output.setText(join(resourceController.queryAvailable()));
    }

    private void doSubmit() {
        String resourceId = JOptionPane.showInputDialog(this, "资源 ID：");
        if (resourceId == null) {
            return;
        }
        String start = JOptionPane.showInputDialog(this, "开始时间（yyyy-MM-dd HH:mm）：");
        String end = JOptionPane.showInputDialog(this, "结束时间（yyyy-MM-dd HH:mm）：");
        String remark = JOptionPane.showInputDialog(this, "备注（可空）：");
        Result<ReserveRecord> r = reserveController.submit(
                resourceId.trim(), start, end, remark == null ? "" : remark, operator);
        output.setText(r.getMsg());
    }

    private void showMine() {
        Result<List<ReserveRecord>> r = reserveController.myList(operator);
        if (r == null || !r.isSuccess()) {
            output.setText(r == null ? "操作无响应" : r.getMsg());
            return;
        }
        StringBuilder sb = new StringBuilder(r.getMsg()).append("\n");
        for (ReserveRecord record : r.getData()) {
            sb.append(record.toDisplayString()).append("\n");
        }
        output.setText(sb.toString());
    }

    private void doCancel() {
        String id = JOptionPane.showInputDialog(this, "要取消的预约编号：");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        Result<ReserveRecord> r = reserveController.cancel(id.trim(), operator);
        output.setText(r.getMsg());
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
