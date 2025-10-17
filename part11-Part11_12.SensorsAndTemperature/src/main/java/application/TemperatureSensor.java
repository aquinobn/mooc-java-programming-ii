package application;

import java.util.Random;

public class TemperatureSensor implements Sensor {

    private SensorState state;    

    public TemperatureSensor() {
        this.state = SensorState.OFF;
    }

    @Override
    public boolean isOn() {
        return state == SensorState.ON;
    }

    @Override
    public int read() {
        if (state.equals(SensorState.ON)) {
            return new Random().nextInt(61) - 30;
        }
        throw new IllegalStateException("Tempeture sensor can't be OFF.");
    }

    @Override
    public void setOff() {
        state = SensorState.OFF;
        
    }

    @Override
    public void setOn() {
        state = SensorState.ON;
        
    }
    
}
