public class SmartHomeManager {
    private Device[] generateDevices()
    {
        Device [] devices = new Device[10];
        devices[0] = new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000);
        devices[1] = new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000);
        devices[2] = new RGBLight("Gaming Room Light").setColor("Blue").setBrightness(90).setTemperature(3500);
        devices[3] = new RGBLight("Bedroom Light").setColor("Purple").setBrightness(30).setTemperature(2700);
        Thermostat ac1 = new Thermostat("Living Room AC");
        ac1.setTargetTemperature(24);
        devices[4] = ac1;
        Thermostat ac2 = new Thermostat("Bedroom AC");
        ac2.setTargetTemperature(20);
        devices[5] = ac2;
        SecurityCamera camera1=new SecurityCamera("Entrance Camera");
        camera1.setNightVision(true);
        devices[6]=camera1;
        SecurityCamera camera2=new SecurityCamera("Garden Camera");
        camera2.setNightVision(false);
        devices[7]=camera2;
        SmartLock lock1=new SmartLock("Front Door");
        lock1.lock();
        devices[8]=lock1;
        SmartLock lock2=new SmartLock("Back Door");
        lock2.unlock();
        devices[9]=lock2;

        return devices;
    }

    public void printDevices(Device[] devices)
    {
        for (Device device : devices) {
            System.out.println(device.toString());
        }
    }
    public void operateActiveDevices(Device[] devices)
    {
        for (Device device : devices) {
           if(device.isPoweredOn())
               device.operate();
        }
    }
    public int countActiveDevices(Device[] devices)
    {
        int count=0;
        for (Device device : devices) {
            if(device.isPoweredOn())
               count++;
        }
        return count;
    }
    public void turnOffAllDevices(Device[] devices)
    {
        for (Device device : devices) {
            device.turnOff();
        }
    }
    public void start()
    {
        Device [] devices=generateDevices();
        printDevices(devices);
        for(int i = 0;i<=6;i+=2)
            devices[i].turnOn();
        devices[9].turnOn();
        System.out.println(countActiveDevices(devices));
        operateActiveDevices(devices);
        devices[2].turnOff();
        System.out.println(countActiveDevices(devices));
        turnOffAllDevices(devices);
        System.out.println(countActiveDevices(devices));
        printDevices(devices);
    }





}
