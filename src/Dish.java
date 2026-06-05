//菜品实体类
public class Dish {
    private int id;            //菜品编号
    private String name;       //菜品名称
    private double price;      //价格
    private String category;   //分类：主食/凉菜/热菜/饮品
    private int available;     //是否可用：1可用 0下架

    public Dish() {
    }

    public Dish(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = 1;
    }

    public Dish(int id, String name, double price, String category, int available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = (available == 1) ? "在售" : "已下架";
        return String.format("编号：%d | 名称：%s | 价格：%.2f元 | 分类：%s | 状态：%s",
                id, name, price, category, status);
    }
}
