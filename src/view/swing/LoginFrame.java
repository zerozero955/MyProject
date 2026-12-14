package view.swing;

import common.Result;
import controller.UserController;
import entity.User;

import javax.swing.*;
import java.awt.*;

/**
 * 登录窗口：只收集参数 -> 调 UserController -> 用弹窗展示 Result
 * 红线：不 import service / dao，界面里没有任何业务规则
 *
 * <p>所属层：视图层（Swing 拓展）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class LoginFrame extends JFrame{

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField(16);
    private final UserController userController = new UserController();

    public LoginFrame() {
        super("校园资源预约系统 - 登录");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 8, 8));

        add(new JLabel("账号："));
        add(usernameField);
        add(new JLabel("密码："));
        add(passwordField);

        JButton loginBtn = new JButton("登录");
        JButton registerBtn = new JButton("去注册");
        add(loginBtn);
        add(registerBtn);

        loginBtn.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> new RegisterFrame(this).setVisible(true));

        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setSize(360, 200);
        setLocationRelativeTo(null);
    }

    private void doLogin () {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        Result<User> result = userController.login(username, password);
        if (!result.isSuccess()) {JOptionPane.showMessageDialog(this, result.getMsg(), "登录失败",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        User user = result.getData();
        dispose();
        if ("admin".equals(user.getRole())) {new AdminFrame(user).setVisible(true);
            } else {
            new StudentFrame(user).setVisible(true);
        }
    }

}