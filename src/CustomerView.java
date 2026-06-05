import javax.swing.*;
import java.awt.*;
import java.util.List;

//顾客界面（Swing）
public class CustomerView extends JFrame {
    private DishDAO dishDAO = new DishDAO();
    private OrderDAO orderDAO = new OrderDAO();
    private User currentUser;
    private LoginView loginView;
    private JTextArea textArea;

    public CustomerView(User user, LoginView loginView) {
        this.currentUser = user;
        this.loginView = loginView;

        setTitle("餐厅点餐系统 - 顾客");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //顶部标签
        JLabel topLabel = new JLabel("欢迎，" + user.getUsername() + "！", JLabel.CENTER);
        topLabel.setFont(new Font("宋体", Font.BOLD, 16));
        topLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(topLabel, BorderLayout.NORTH);

        //左侧按钮面板
        JPanel btnPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] btnNames = {"浏览菜品", "搜索菜品", "点餐下单", "查看我的订单", "取消订单", "退出登录"};
        for (String name : btnNames) {
            JButton btn = new JButton(name);
            btn.setFont(new Font("宋体", Font.PLAIN, 14));
            btnPanel.add(btn);

            switch (name) {
                case "浏览菜品":
                    btn.addActionListener(e -> viewDishes());
                    break;
                case "搜索菜品":
                    btn.addActionListener(e -> searchDishes());
                    break;
                case "点餐下单":
                    btn.addActionListener(e -> placeOrder());
                    break;
                case "查看我的订单":
                    btn.addActionListener(e -> viewMyOrders());
                    break;
                case "取消订单":
                    btn.addActionListener(e -> cancelOrder());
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

    private void viewDishes() {
        List<Dish> list = dishDAO.getAllDishes();
        if (list.isEmpty()) {
            textArea.setText("暂无可点菜品！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("========== 菜品列表 ==========\n\n");
        for (Dish dish : list) {
            sb.append(dish).append("\n");
        }
        textArea.setText(sb.toString());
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

    private void placeOrder() {
        //先显示菜品
        List<Dish> dishList = dishDAO.getAllDishes();
        if (dishList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "暂无可点菜品！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Dish dish : dishList) {
            sb.append(dish).append("\n");
        }
        textArea.setText("========== 菜品列表 ==========\n\n" + sb.toString());

        JTextField dishIdField = new JTextField();
        JTextField qtyField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 10));
        panel.add(new JLabel("菜品编号："));
        panel.add(dishIdField);
        panel.add(new JLabel("数量："));
        panel.add(qtyField);

        int result = JOptionPane.showConfirmDialog(this, panel, "点餐下单", JOptionPane.OK_CANCEL_OPTION);
        if (result != JOptionPane.OK_OPTION) return;

        try {
            int dishId = Integer.parseInt(dishIdField.getText().trim());
            Dish dish = dishDAO.getDishById(dishId);
            if (dish == null || dish.getAvailable() != 1) {
                JOptionPane.showMessageDialog(this, "菜品不存在或已下架！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int quantity = Integer.parseInt(qtyField.getText().trim());
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "数量必须大于0！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double total = dish.getPrice() * quantity;
            int confirm = JOptionPane.showConfirmDialog(this,
                    String.format("确认下单：%s x%d\n合计：%.2f元", dish.getName(), quantity, total),
                    "确认下单", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                OrderRecord order = new OrderRecord(currentUser.getId(), dishId, quantity);
                if (orderDAO.createOrder(order)) {
                    JOptionPane.showMessageDialog(this, "下单成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "下单失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "输入格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void viewMyOrders() {
        List<OrderRecord> list = orderDAO.getOrdersByUser(currentUser.getId());
        if (list.isEmpty()) {
            textArea.setText("暂无订单！");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("========== 我的订单 ==========\n\n");
        for (OrderRecord order : list) {
            sb.append(order).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void cancelOrder() {
        List<OrderRecord> list = orderDAO.getOrdersByUser(currentUser.getId());
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "暂无订单！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (OrderRecord order : list) {
            sb.append(order).append("\n");
        }
        textArea.setText("========== 我的订单 ==========\n\n" + sb.toString());

        String idStr = JOptionPane.showInputDialog(this, "请输入要取消的订单编号：");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int id = Integer.parseInt(idStr.trim());
            OrderRecord order = orderDAO.getOrderById(id);
            if (order == null) {
                JOptionPane.showMessageDialog(this, "订单不存在！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (order.getUserId() != currentUser.getId()) {
                JOptionPane.showMessageDialog(this, "无法操作他人的订单！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if ("已取消".equals(order.getStatus())) {
                JOptionPane.showMessageDialog(this, "该订单已取消！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if ("已完成".equals(order.getStatus())) {
                JOptionPane.showMessageDialog(this, "已完成的订单无法取消！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "确认取消订单 #" + id + "？\n菜品：" + order.getDishName() + " x" + order.getQuantity(),
                    "确认取消", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (orderDAO.updateOrderStatus(id, "已取消")) {
                    JOptionPane.showMessageDialog(this, "订单已取消！", "成功", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "取消失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "编号格式不正确！", "提示", JOptionPane.WARNING_MESSAGE);
        }
    }
}
