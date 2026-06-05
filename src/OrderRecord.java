import java.sql.Timestamp;

//订单实体类
public class OrderRecord {
    private int id;            //订单编号
    private int userId;        //下单用户编号
    private int dishId;        //菜品编号
    private String dishName;   //菜品名称（用于展示，非数据库字段）
    private String username;   //用户名（用于展示，非数据库字段）
    private int quantity;      //数量
    private Timestamp orderTime; //下单时间
    private String status;     //状态：已下单/已完成/已取消

    public OrderRecord() {
    }

    public OrderRecord(int userId, int dishId, int quantity) {
        this.userId = userId;
        this.dishId = dishId;
        this.quantity = quantity;
        this.status = "已下单";
    }

    public OrderRecord(int id, int userId, int dishId, int quantity, Timestamp orderTime, String status) {
        this.id = id;
        this.userId = userId;
        this.dishId = dishId;
        this.quantity = quantity;
        this.orderTime = orderTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getDishId() {
        return dishId;
    }

    public void setDishId(int dishId) {
        this.dishId = dishId;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Timestamp getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Timestamp orderTime) {
        this.orderTime = orderTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("订单编号：%d | 用户：%s | 菜品：%s | 数量：%d | 时间：%s | 状态：%s",
                id, username, dishName, quantity, orderTime, status);
    }
}
