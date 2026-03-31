package likelion;

public class ProteinShake extends Beverage {

    private int protein;

    public ProteinShake(String name, int price,
                        int stock, int protein) {
        super(name, price, stock);
        this.protein = protein;
    }

    @Override
    public void displayInfo() {
        System.out.println("이름: " + getName());
        System.out.println("가격: " + getPrice() + "원");
        System.out.println("재고: " + getStock() + "개");
        System.out.println("단백질: " + protein + "g");
    }
}
