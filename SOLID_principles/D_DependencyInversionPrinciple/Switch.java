package SOLID_principles.D_DependencyInversionPrinciple;

public class Switch {
    private final Switchable device;
    
    Switch(Switchable device) {
        this.device = device;
    }

    void press() {
        device.turnOn();
    }
}
