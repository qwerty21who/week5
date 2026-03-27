
class SmartDevice {

    private String  brand;
    private boolean isPowerOn;

    public SmartDevice(String brand, boolean isPowerOn) {
        this.brand     = brand;
        this.isPowerOn = isPowerOn;
    }


    public String  getBrand()     { return brand; }
    public boolean isPowerOn()    { return isPowerOn; }
}

class Hub<T> {

    private T device;

    public void storeDevice(T item) {
        this.device = item;
    }


    public T getDevice() {
        return device;
    }


    public void statusReport() {
        if (device == null) {
            System.out.println("Hub is empty - no device connected.");
        } else {
            System.out.println("Hub Status: Device is connected -> " + device);
        }
    }
}


public class Problem2 {

    public static void main(String[] args) {


        SmartDevice lamp = new SmartDevice("Philips", true);
        SmartDevice tv   = new SmartDevice("Samsung", false);

        Hub<SmartDevice> livingRoomHub = new Hub<>();


        livingRoomHub.storeDevice(lamp);

        System.out.println("=== Smart Home Hub ===");
        livingRoomHub.statusReport();

        SmartDevice connectedDevice = livingRoomHub.getDevice();
        System.out.println("Connected brand : " + connectedDevice.getBrand());
        System.out.println("Is powered on   : " + connectedDevice.isPowerOn());

        System.out.println();

        livingRoomHub.storeDevice(tv);
        livingRoomHub.statusReport();

        SmartDevice connectedDevice2 = livingRoomHub.getDevice();
        System.out.println("Connected brand : " + connectedDevice2.getBrand());
        System.out.println("Is powered on   : " + connectedDevice2.isPowerOn());

    }
}
