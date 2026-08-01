package models;

import enums.SlotType;

public class ParkingSpace {
    public boolean isAvailable;
    public SlotType slotType;
    public int slotId;


    public ParkingSpace(boolean isAvailable, SlotType slotType, int slotId) {
        this.isAvailable = isAvailable;
        this.slotType = slotType;
        this.slotId = slotId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public void setSlotType(SlotType slotType) {
        this.slotType = slotType;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    
}
