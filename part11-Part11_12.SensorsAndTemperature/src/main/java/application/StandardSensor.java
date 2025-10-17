package application;

public class StandardSensor implements Sensor {

    private int value;

    public StandardSensor(int value) {
        this.value = value;
    }

    @Override
    public boolean isOn() {
        return true;
    }

    @Override
    public int read() {
        return this.value;
    }

    @Override
    public void setOff() {
        // standard sensor doesn't change state
    }

    @Override
    public void setOn() {
        // standard sensor doesn't change state
    }
    
}
