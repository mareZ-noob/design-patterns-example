public class AbstractFactoryBefore {
    public static void main(String[] args) {
        System.out.println("-----Windows Application-----");
        Application winApp = new Application("Windows");
        winApp.createUI();
        
        System.out.println("-----Mac Application-----");
        Application macApp = new Application("Mac");
        macApp.createUI();
    }
}

// Windows components
class WindowsButton {
    public void render() {
        System.out.println("Rendering Windows style button");
    }
}

class WindowsCheckbox {
    public void render() {
        System.out.println("Rendering Windows style checkbox");
    }
}

// Mac components
class MacButton {
    public void render() {
        System.out.println("Rendering Mac style button");
    }
}

class MacCheckbox {
    public void render() {
        System.out.println("Rendering Mac style checkbox");
    }
}

// Application cần tạo UI components dựa trên OS
class Application {
    private String os;
    
    public Application(String os) {
        this.os = os;
    }
    
    public void createUI() {
        // Logic rối rắm với nhiều if-else
        if (os.equals("Windows")) {
            WindowsButton button = new WindowsButton();
            WindowsCheckbox checkbox = new WindowsCheckbox();
            button.render();
            checkbox.render();
        } else if (os.equals("Mac")) {
            MacButton button = new MacButton();
            MacCheckbox checkbox = new MacCheckbox();
            button.render();
            checkbox.render();
        }
        // Thêm OS mới phải sửa code ở đây
    }
}