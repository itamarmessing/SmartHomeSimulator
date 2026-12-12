public final class SmartLock extends Device{
private boolean locked;
    public SmartLock(String name)
    {
        super(name);
        this.locked=true;
    }
    public void lock()
    {
        this.locked=true;
    }
    public void unlock()
    {
        this.locked=false;
    }
    @Override
    public void operate() {
        System.out.println(getName() + " is locked" + locked);
    }

    @Override
    public String toString() {
        return super.toString() + " | locked: " + locked;
    }



}


