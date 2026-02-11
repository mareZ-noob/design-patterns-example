public class DecoratorBefore {
    public static void main(String[] args) {
        Coffee coffeeMilkSugar = new PureCoffeeWithMilkAndSugar();
        System.out.println("-----Pure Coffee with Milk and Sugar-----");
        System.out.println("Cost: " + coffeeMilkSugar.getCost());
        System.out.println("Description: " + coffeeMilkSugar.getDescription());

        Coffee coffeeMilk = new PureCoffeeWithMilk();
        System.out.println("-----Pure Coffee with Milk-----");
        System.out.println("Cost: " + coffeeMilk.getCost());
        System.out.println("Description: " + coffeeMilk.getDescription());

        // Thêm nguyên liệu cần tạo thêm Class tương ứng => Cần Decorator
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
        return "Pure Coffee";
    }
}

class PureCoffeeWithMilk implements Coffee {
    @Override
    public double getCost() {
        return 26_500;
    }

    @Override
    public String getDescription() {
        return "Pure Coffee, with Milk.";
    }
}

class PureCoffeeWithSugar implements Coffee {
    @Override
    public double getCost() {
        return 21_500;
    }

    @Override
    public String getDescription() {
        return "Pure Coffee, with Sugar.";
    }
}

class PureCoffeeWithMilkAndSugar implements Coffee {
    @Override
    public double getCost() {
        return 31_500;
    }

    @Override
    public String getDescription() {
        return "Pure Coffee, with Milk and Sugar.";
    }
}