import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//登录注册界面（Swing）
public class LoginView extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmField;
    private JLabel confirmLabel;
    private JButton loginBtn;
    private JButton registerBtn;
    private boolean isRegisterMode = false;
    private UserDAO userDAO = new UserDAO();

    public LoginView() {
        setTitle("餐厅点餐系统 - 登录");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //标题
        JLabel titleLabel = new JLabel("餐厅点餐系统", JLabel.CENTER);
        titleLabel.setFont(new Font("宋体", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        //用户名
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("用户名："), gbc);
        usernameField = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);

        //密码
        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("密  码："), gbc);
        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);

        //确认密码（注册用）
        gbc.gridy = 3;
        gbc.gridx = 0;
        confirmLabel = new JLabel("确认密码：");
        confirmLabel.setVisible(false);
        mainPanel.add(confirmLabel, gbc);
        confirmField = new JPasswordField(15);
        confirmField.setVisible(false);
        gbc.gridx = 1;
        mainPanel.add(confirmField, gbc);

        //按钮面板
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        loginBtn = new JButton("登  录");
        registerBtn = new JButton("注  册");
        JButton exitBtn = new JButton("退  出");
        btnPanel.add(loginBtn);
        btnPanel.add(registerBtn);
        btnPanel.add(exitBtn);
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);

        //登录按钮
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isRegisterMode) {
                    //返回登录模式
                    switchToLoginMode();
                } else {
                    doLogin();
                }
            }
        });

        //注册按钮
        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isRegisterMode) {
                    //切换到注册模式
                    switchToRegisterMode();
                } else {
                    doRegister();
                }
            }
        });

        //退出按钮
        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void switchToRegisterMode() {
        isRegisterMode = true;
        confirmLabel.setVisible(true);
        confirmField.setVisible(true);
        registerBtn.setText("确认注册");
        loginBtn.setText("返回登录");
    }

    private void switchToLoginMode() {
        isRegisterMode = false;
        confirmLabel.setVisible(false);
        confirmField.setVisible(false);
        registerBtn.setText("注  册");
        loginBtn.setText("登  录");
        confirmField.setText("");
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户名和密码不能为空！", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User user = userDAO.login(username, password);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "用户名或密码错误！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "登录成功！欢迎，" + username, "成功", JOptionPane.INFORMATION_MESSAGE);
        this.setVisible(false);

        if ("admin".equals(user.getRole())) {
            new AdminView(user, this);
        } else {
            new CustomerView(user, this);
        }
    }

    private void doRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户名和密码不能为空！", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "两次密码输入不一致！", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (userDAO.isUsernameExists(username)) {
            JOptionPane.showMessageDialog(this, "该用户名已被注册！", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        User user = new User(username, password, "customer");
        if (userDAO.register(user)) {
            JOptionPane.showMessageDialog(this, "注册成功！请登录。", "成功", JOptionPane.INFORMATION_MESSAGE);
            switchToLoginMode();
            usernameField.setText("");
            passwordField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "注册失败，请稍后重试！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showLogin() {
        this.setVisible(true);
        usernameField.setText("");
        passwordField.setText("");
        confirmField.setText("");
        switchToLoginMode();
    }
}
