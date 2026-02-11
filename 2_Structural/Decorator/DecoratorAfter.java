public class DecoratorAfter {
    public static void main(String[] args) {
        Coffee coffeeMilkSugar = new MilkDecorator(new SugarDecorator(new PureCoffee()));
        System.out.println("-----Pure Coffee with Milk and Sugar-----");
        System.out.println("Cost: " + coffeeMilkSugar.getCost());
        System.out.println("Description: " + coffeeMilkSugar.getDescription());

        Coffee coffeeMilk = new MilkDecorator((new PureCoffee()));
        System.out.println("-----Pure Coffee with Milk-----");
        System.out.println("Cost: " + coffeeMilk.getCost());
        System.out.println("Description: " + coffeeMilk.getDescription());

        // Để đỡ rối, ta sẽ nhìn vào cách khởi tạo của Decorator: là các Object lồng nhau
        // Đầu tiên, lớp CoffeeDecorator phải chứa Coffee làm tham số cho Constructor (Composition)
        // Thứ hai, lớp CoffeeDecorator cũng phải implements Coffee Interface như khởi tạo trên
        // Pattern này giúp ta thêm nhiều feature hơn cho 1 Class
    }
}

interface Coffee {
    double getCost();
    String getDescription();
}

class PureCoffee implements Coffee {
    @Override
    public double getCost() {
        return 16_500;
    }

    @Override
    public String getDescription() {
        return "Pure Coffee, ";
    }
}

class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public double getCost() {
        return coffee.getCost();
    }

    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
}

class MilkDecorator extends CoffeeDecorator {

    MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 10_000;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + "with Milk.";
    }
}

class SugarDecorator extends CoffeeDecorator {

    SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 5_000;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + "with Sugar, ";
    }
}
