import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//订单数据访问类
public class OrderDAO {

    //创建订单
    public boolean createOrder(OrderRecord order) {
        String sql = "INSERT INTO order_record(user_id, dish_id, quantity, order_time, status) VALUES(?, ?, ?, NOW(), '已下单')";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getDishId());
            pstmt.setInt(3, order.getQuantity());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return false;
    }

    //查询某用户的所有订单
    public List<OrderRecord> getOrdersByUser(int userId) {
        String sql = "SELECT o.*, d.name AS dish_name FROM order_record o " +
                "JOIN dish d ON o.dish_id = d.id WHERE o.user_id = ? ORDER BY o.order_time DESC";
        List<OrderRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                OrderRecord order = new OrderRecord();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setDishId(rs.getInt("dish_id"));
                order.setDishName(rs.getString("dish_name"));
                order.setQuantity(rs.getInt("quantity"));
                order.setOrderTime(rs.getTimestamp("order_time"));
                order.setStatus(rs.getString("status"));
                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    //查询所有订单（管理员用）
    public List<OrderRecord> getAllOrders() {
        String sql = "SELECT o.*, d.name AS dish_name, u.username FROM order_record o " +
                "JOIN dish d ON o.dish_id = d.id " +
                "JOIN user u ON o.user_id = u.id ORDER BY o.order_time DESC";
        List<OrderRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                OrderRecord order = new OrderRecord();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setDishId(rs.getInt("dish_id"));
                order.setDishName(rs.getString("dish_name"));
                order.setUsername(rs.getString("username"));
                order.setQuantity(rs.getInt("quantity"));
                order.setOrderTime(rs.getTimestamp("order_time"));
                order.setStatus(rs.getString("status"));
                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    //修改订单状态
    public boolean updateOrderStatus(int id, String status) {
        String sql = "UPDATE order_record SET status = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, status);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return false;
    }

    //根据订单编号获取订单
    public OrderRecord getOrderById(int id) {
        String sql = "SELECT o.*, d.name AS dish_name, u.username FROM order_record o " +
                "JOIN dish d ON o.dish_id = d.id " +
                "JOIN user u ON o.user_id = u.id WHERE o.id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                OrderRecord order = new OrderRecord();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setDishId(rs.getInt("dish_id"));
                order.setDishName(rs.getString("dish_name"));
                order.setUsername(rs.getString("username"));
                order.setQuantity(rs.getInt("quantity"));
                order.setOrderTime(rs.getTimestamp("order_time"));
                order.setStatus(rs.getString("status"));
                return order;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return null;
    }
}
