import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

//管理员界面（Swing）
public class AdminView extends JFrame {
    private DishDAO dishDAO = new DishDAO();
    private OrderDAO orderDAO = new OrderDAO();
    private User currentUser;
    private LoginView loginView;
    private JTextArea textArea;

    public AdminView(User user, LoginView loginView) {
        this.currentUser = user;
        this.loginView = loginView;

        setTitle("餐厅点餐系统 - 管理员");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //顶部标签
        JLabel topLabel = new JLabel("欢迎，管理员 " + user.getUsername() + "！", JLabel.CENTER);
        topLabel.setFont(new Font("宋体", Font.BOLD, 16));
        topLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(topLabel, BorderLayout.NORTH);

        //左侧按钮面板
        JPanel btnPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] btnNames = {"查看所有菜品", "添加菜品", "修改菜品", "删除菜品", "搜索菜品", "查看所有订单", "修改订单状态", "退出登录"};
        for (String name : btnNames) {
            JButton btn = new JButton(name);
            btn.setFont(new Font("宋体", Font.PLAIN, 14));
            btnPanel.add(btn);

            switch (name) {
                case "查看所有菜品":
                    btn.addActionListener(e -> viewAllDishes());
                    break;
                case "添加菜品":
                    btn.addActionListener(e -> addDish());
                    break;
                case "修改菜品":
                    btn.addActionListener(e -> updateDish());
                    break;
                case "删除菜品":
                    btn.addActionListener(e -> deleteDish());
                    break;
                case "搜索菜品":
                    btn.addActionListener(e -> searchDishes());
                    break;
                case "查看所有订单":
                    btn.addActionListener(e -> viewAllOrders());
                    break;
                case "修改订单状态":
                    btn.addActionListener(e -> updateOrderStatus());
                    break;
                case "退出登录":
                    btn.addActionListener(e -> {
                        this.dispose();
                        loginView.showLogin();
                    });
                    break;
            }
        }

        add(btnPanel, BorderLayout.WEST);

        //右侧显示区域
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("宋体", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void viewAllDishes() {
        List<Dish> list = dishDAO.getAllDishesAdmin();
        if (list.isEmpty()) {
            textArea.setText("暂无菜品！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("========== 所有菜品 ==========\n\n");
        for (Dish dish : list) {
            sb.append(dish).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void addDish() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JComboBox<String> categoryBox = new JComboBox<>(new String[]{"热菜", "凉菜", "主食", "饮品"});

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 10));
        panel.add(new JLabel("菜品名称："));
        panel.add(nameField);
        panel.add(new JLabel("菜品价格："));
        panel.add(priceField);
        panel.add(new JLabel("菜品分类："));
        panel.add(categoryBox);

        int result = JOptionPane.showConfirmDialog(this, panel, "添加菜品", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            String priceStr = priceField.getText().trim();
            String category = (String) categoryBox.getSelectedItem();

            if (name.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "所有字段不能为空！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double price = Double.parseDouble(priceStr);
                if (price <= 0) {
                    JOptionPane.showMessageDialog(this, "价格必须大于0！", "提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Dish dish = new Dish(name, price, category);
                if (dishDAO.addDish(dish)) {
                    JOptionPane.showMessageDialog(this, "菜品添加成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "菜品添加失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "价格格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void updateDish() {
        String idStr = JOptionPane.showInputDialog(this, "请输入要修改的菜品编号：");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Dish dish = dishDAO.getDishById(id);
            if (dish == null) {
                JOptionPane.showMessageDialog(this, "菜品不存在！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            JTextField nameField = new JTextField(dish.getName());
            JTextField priceField = new JTextField(String.valueOf(dish.getPrice()));
            JComboBox<String> categoryBox = new JComboBox<>(new String[]{"热菜", "凉菜", "主食", "饮品"});
            categoryBox.setSelectedItem(dish.getCategory());

            JPanel panel = new JPanel(new GridLayout(3, 2, 5, 10));
            panel.add(new JLabel("新名称："));
            panel.add(nameField);
            panel.add(new JLabel("新价格："));
            panel.add(priceField);
            panel.add(new JLabel("新分类："));
            panel.add(categoryBox);

            int result = JOptionPane.showConfirmDialog(this, panel, "修改菜品（当前：" + dish.getName() + "）", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                String name = nameField.getText().trim();
                String priceStr = priceField.getText().trim();
                String category = (String) categoryBox.getSelectedItem();

                if (name.isEmpty() || priceStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "所有字段不能为空！", "提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double price = Double.parseDouble(priceStr);
                if (price <= 0) {
                    JOptionPane.showMessageDialog(this, "价格必须大于0！", "提示", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                dish.setName(name);
                dish.setPrice(price);
                dish.setCategory(category);
                if (dishDAO.updateDish(dish)) {
                    JOptionPane.showMessageDialog(this, "菜品修改成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "菜品修改失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "编号格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteDish() {
        String idStr = JOptionPane.showInputDialog(this, "请输入要删除的菜品编号：");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            Dish dish = dishDAO.getDishById(id);
            if (dish == null) {
                JOptionPane.showMessageDialog(this, "菜品不存在！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确认删除菜品：" + dish.getName() + "？", "确认删除", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (dishDAO.deleteDish(id)) {
                    JOptionPane.showMessageDialog(this, "菜品删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "菜品删除失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "编号格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void searchDishes() {
        String keyword = JOptionPane.showInputDialog(this, "请输入搜索关键词：");
        if (keyword == null || keyword.trim().isEmpty()) return;

        List<Dish> list = dishDAO.searchDishes(keyword.trim());
        if (list.isEmpty()) {
            textArea.setText("未找到相关菜品！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("========== 搜索结果：").append(keyword).append(" ==========\n\n");
        for (Dish dish : list) {
            sb.append(dish).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void viewAllOrders() {
        List<OrderRecord> list = orderDAO.getAllOrders();
        if (list.isEmpty()) {
            textArea.setText("暂无订单！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("========== 所有订单 ==========\n\n");
        for (OrderRecord order : list) {
            sb.append(order).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void updateOrderStatus() {
        List<OrderRecord> list = orderDAO.getAllOrders();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "暂无订单！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (OrderRecord order : list) {
            sb.append(order).append("\n");
        }
        textArea.setText("========== 所有订单 ==========\n\n" + sb.toString());

        String idStr = JOptionPane.showInputDialog(this, "请输入要修改的订单编号：");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            OrderRecord order = orderDAO.getOrderById(id);
            if (order == null) {
                JOptionPane.showMessageDialog(this, "订单不存在！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String[] options = {"已完成", "已取消"};
            int choice = JOptionPane.showOptionDialog(this,
                    "当前状态：" + order.getStatus() + "\n请选择新状态：",
                    "修改订单状态", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);

            if (choice >= 0) {
                String newStatus = options[choice];
                if (orderDAO.updateOrderStatus(id, newStatus)) {
                    JOptionPane.showMessageDialog(this, "订单状态修改成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "订单状态修改失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "编号格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }
}
