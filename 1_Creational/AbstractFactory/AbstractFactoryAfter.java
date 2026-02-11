public class AbstractFactoryAfter {
    public static void main(String[] args) {
        // Chọn factory dựa trên OS
        GUIFactory factory;
        String os = "Windows";
        
        if (os.equals("Windows")) {
            factory = new WindowsFactory();
        } else {
            factory = new MacFactory();
        }
        
        System.out.println("-----Windows Application-----");
        Application app = new Application(factory);
        app.render();
        
        // Dễ dàng chuyển sang Mac
        System.out.println("-----Mac Application-----");
        Application macApp = new Application(new MacFactory());
        macApp.render();
    }
}

// Abstract products
interface Button {
    void render();
}

interface Checkbox {
    void render();
}

// Concrete products - Windows family
class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Windows style button");
    }
}

class WindowsCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering Windows style checkbox");
    }
}

// Concrete products - Mac family
class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac style button");
    }
}

class MacCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering Mac style checkbox");
    }
}

// Abstract Factory
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// Concrete Factories
class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }
    
    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }
    
    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

// Application chỉ làm việc với abstract interfaces
class Application {
    private Button button;
    private Checkbox checkbox;
    
    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }
    
    public void render() {
        button.render();
        checkbox.render();
    }
}
