public class SecurityCamera extends Device{
private boolean nightVision;
    public SecurityCamera(String name)
    {
        super(name);
        this.nightVision=false;
    }
    public void setNightVision(boolean enabled)
    {
        this.nightVision=enabled;
    }
    @Override
    public void operate() {
        System.out.println(getName() + " Recording(Night Vision: " + (nightVision ? "ON" : "OFF") + ")");
    }

    @Override
    public String toString() {
        return super.toString() + " | nightVision: " + nightVision;
    }

}
