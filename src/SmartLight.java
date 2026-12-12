public class SmartLight extends Device{
private int brightness;
private int tempreture;

 public SmartLight(String name)
 {
     super(name);
     this.brightness=50;
     this.tempreture=3000;
 }
    public SmartLight setBrightness(int value)
    {
        if(value>=0&&value<=100)
            this.brightness=value;
        return this;
    }
    public SmartLight setTemperature(int value)
    {
        if(value>=2700&&value<=6500)
            this.tempreture=value;
        return this;
    }
    @Override
    public void operate(){
        System.out.println("name: " + getName() + " brightness: " + brightness + " temperature: " + tempreture);
    }

    @Override
    public String toString() {
        return super.toString() + " | brightness: " + brightness + " | temperature:" + tempreture;
    }


}
