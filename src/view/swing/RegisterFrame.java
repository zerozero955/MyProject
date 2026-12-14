package view.swing;

import common.Result;
import controller.UserController;
import entity.User;

import javax.swing.*;
import java.awt.*;

/**
 * 注册窗口：同样的"收集 -> Controller -> 弹窗"三段式
 *
 * <p>所属层：视图层（Swing 拓展）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class RegisterFrame extends JFrame{

    private final JTextField usernameField = new JTextField(16);
    private final JPasswordField passwordField = new JPasswordField(16);
    private final UserController userController = new UserController();

    public RegisterFrame(JFrame parent) {
        super("用户注册");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 8, 8));

        add(new JLabel("用户名："));
        add(usernameField);
        add(new JLabel("密码（至少6位）："));
        add(passwordField);

        JButton submit = new JButton("提交注册");
        add(new JLabel(""));
        add(submit);

        submit.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            Result<User> result = userController.register(username, password);
            JOptionPane.showMessageDialog(parent, result.getMsg(),
                    result.isSuccess() ? "注册成功" : "注册失败",
                    result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE
                            : JOptionPane.WARNING_MESSAGE);
            if (result.isSuccess()) {
                dispose();
            }
        });

        setSize(380, 190);
        setLocationRelativeTo(parent);
    }

}
