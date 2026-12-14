package view.swing;

import javax.swing.*;

/**
 * Swing 启动入口：只负责把首窗口放到事件分发线程里打开
 * 与 SystemMain（控制台入口）并存，核心业务代码两边共用
 *
 * <p>所属层：视图层（Swing 拓展）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class SwingApp {
    public static void main(String[] args){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e){
            // 外观设置失败不影响功能，用默认外观
        }
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
