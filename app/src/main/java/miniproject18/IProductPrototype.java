package miniproject18;

public interface IProductPrototype {
    IProductPrototype clone();

    int getProductId();
    String getProductType();
    String getPrice();
    String getYear();
    String getColor();
    String getCondition();
    String getName();
}