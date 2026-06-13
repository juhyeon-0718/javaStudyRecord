package section13;

import section13.MyCar.Promotion;

class MyCar {
    private int price;
    private String myName;

    MyCar(String myName, int price) {
        this.myName = myName;
        this.price = price;

    }
     class Promotion {
            int discount() {
                int discount = 0;
                discount = price / 100;
                return discount;
            }

        }
        
    String getInfo() {
        return "차량: " + myName + ", 가격: " + price;

       
    }
}

public class Practice {
    public static void main(String[] args) {
        MyCar myCar = new MyCar("소나타", 3000);
        Promotion promotion = myCar.new Promotion();


        System.out.println(myCar.getInfo() + ", 할인금액 : " + promotion.discount());
    }
}
