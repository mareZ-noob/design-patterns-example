public class BridgeAfter {
    public static void main(String[] args) {
        System.out.println("-----Sony Remote-----");
        Device sonyTV = new SonyTV();
        RemoteControl basicRemote = new RemoteControl(sonyTV);
        basicRemote.power();
        basicRemote.channelUp();
        
        System.out.println("-----Advanced Samsung Remote-----");
        Device samsungTV = new SamsungTV();
        AdvancedRemoteControl advancedRemote = new AdvancedRemoteControl(samsungTV);
        advancedRemote.power();
        advancedRemote.setFavoriteChannel();
        advancedRemote.mute();
        
        // Có thể mix & match bất kỳ remote với bất kỳ device
        // Tách abstraction (Remote) khỏi implementation (Device)
        // mà không cần tạo class mới, giải quyết vấn đề bùng nổ Class Hierarchy theo tích Descartes (n Tivi x n Remote)
    }
}

interface Device {
    void turnOn();
    void turnOff();
    void setChannel(int channel);
    void setVolume(int volume);
}

// Implementation
class SonyTV implements Device {
    @Override
    public void turnOn() {
        System.out.println("Sony TV: Turning on");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Sony TV: Turning off");
    }
    
    @Override
    public void setChannel(int channel) {
        System.out.println("Sony TV: Setting channel to " + channel);
    }
    
    @Override
    public void setVolume(int volume) {
        System.out.println("Sony TV: Setting volume to " + volume);
    }
}

class SamsungTV implements Device {
    @Override
    public void turnOn() {
        System.out.println("Samsung TV: Powering on");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Samsung TV: Powering off");
    }
    
    @Override
    public void setChannel(int channel) {
        System.out.println("Samsung TV: Changing channel to " + channel);
    }
    
    @Override
    public void setVolume(int volume) {
        System.out.println("Samsung TV: Adjusting volume to " + volume);
    }
}

// Abstraction
class RemoteControl {
    protected Device device;
    
    public RemoteControl(Device device) {
        this.device = device;
    }
    
    public void power() {
        device.turnOn();
    }
    
    public void channelUp() {
        device.setChannel(1);
    }
    
    public void volumeUp() {
        device.setVolume(10);
    }
}

class AdvancedRemoteControl extends RemoteControl {
    public AdvancedRemoteControl(Device device) {
        super(device);
    }
    
    public void mute() {
        System.out.println("Advanced Remote: Muting");
        device.setVolume(0);
    }
    
    public void setFavoriteChannel() {
        System.out.println("Advanced Remote: Setting favorite channel");
        device.setChannel(7);
    }
}
