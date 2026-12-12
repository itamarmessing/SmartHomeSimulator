public class RGBLight extends SmartLight {
    private String color;
    public RGBLight(String name) {
        super(name);
        this.color="White";
    }
    public RGBLight setColor(String color){
     this.color=color;
     return this;
    }

    @Override
    public void operate(){
        super.operate();
        System.out.println("color: " + color);
    }


    @Override
    public String toString() {
        return super.toString() + " | color: " + color;
    }








}
