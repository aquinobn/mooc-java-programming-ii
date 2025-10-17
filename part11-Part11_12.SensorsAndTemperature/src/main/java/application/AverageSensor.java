package application;

import java.util.ArrayList;
import java.util.List;

public class AverageSensor implements Sensor {

    private List<Sensor> sensors;
    private List<Integer> readings;

    public AverageSensor() {
        this.sensors = new ArrayList<>();
        this.readings = new ArrayList<>();
    }

    @Override
    public boolean isOn() {
        if (sensors.isEmpty()) {
            return false;
        }
        return sensors.stream().allMatch(sensor -> sensor.isOn());
    }

    @Override
    public int read() {
        if (isOn() == false) {
            throw new IllegalStateException("Average sensor is OFF");
        }
        if (sensors.isEmpty()) {
            throw new IllegalStateException("Average sensor is empty.");
        }
        int sum = sensors.stream().mapToInt(sensor -> sensor.read()).sum();
        int average = sum / sensors.size();
        readings.add(average);
        return average;
    }

    @Override
    public void setOff() {
        // turn off all contained sensors
        sensors.forEach(sensor -> sensor.setOff());
    }

    @Override
    public void setOn() {
        // turn on all contained sensors
        sensors.forEach(sensor -> sensor.setOn());
    }

    public void addSensor(Sensor toAdd) {
        if (toAdd == null) {
            return;
        }
        sensors.add(toAdd);
    }

    public List<Integer> readings() {
        return readings;
    }

}
