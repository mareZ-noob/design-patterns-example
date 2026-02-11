public class BridgeBefore {
    public static void main(String[] args) {
        System.out.println("-----Sony Remote-----");
        SonyTV sonyTV = new SonyTV();
        SonyRemote sonyRemote = new SonyRemote(sonyTV);
        sonyRemote.power();
        sonyRemote.channelUp();
        
        System.out.println("-----Samsung Remote-----");
        SamsungTV samsungTV = new SamsungTV();
        SamsungRemote samsungRemote = new SamsungRemote(samsungTV);
        samsungRemote.power();
        samsungRemote.channelUp();

        // Nếu muốn thêm AdvancedRemote cho mỗi brand, phải tạo thêm nhiều class:
        // SonyAdvancedRemote, SamsungAdvancedRemote, LGAdvancedRemote,...
        // Nếu thêm nhiều loại Remote nữa thì có quá nhiều Class Hierarchy
        // Bride sinh ra để tách abstraction (Remote) khỏi implementation (Device)
    }
}

// Implementation
class SonyTV {
    public void turnOn() {
        System.out.println("Sony TV: Turning on");
    }
    
    public void setChannel(int channel) {
        System.out.println("Sony TV: Setting channel to " + channel);
    }
    
    public void setVolume(int volume) {
        System.out.println("Sony TV: Setting volume to " + volume);
    }
}

class SamsungTV {
    public void powerOn() {
        System.out.println("Samsung TV: Powering on");
    }
    
    public void changeChannel(int channel) {
        System.out.println("Samsung TV: Changing channel to " + channel);
    }
    
    public void adjustVolume(int volume) {
        System.out.println("Samsung TV: Adjusting volume to " + volume);
    }
}

// Abstraction
class SonyRemote {
    private SonyTV tv;
    
    public SonyRemote(SonyTV tv) {
        this.tv = tv;
    }
    
    public void power() {
        tv.turnOn();
    }
    
    public void channelUp() {
        tv.setChannel(1);
    }
}

class SamsungRemote {
    private SamsungTV tv;
    
    public SamsungRemote(SamsungTV tv) {
        this.tv = tv;
    }
    
    public void power() {
        tv.powerOn();
    }
    
    public void channelUp() {
        tv.changeChannel(1);
    }
}
