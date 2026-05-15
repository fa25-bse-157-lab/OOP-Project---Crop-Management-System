package crop_management_system.sys;

class CropPrice {
    private int fuel;
    private int labourCost;
    private int waterCost;
    private int fertilizerCost;
    private int transportationCost;


    CropPrice (int fuel ,int labourCost,int waterCost,int fertilizerCost,int transportationCost) {
        this.fuel=fuel;
        this.labourCost=labourCost;
        this.waterCost=waterCost;
        this.fertilizerCost=fertilizerCost;
        this.transportationCost=transportationCost;
    }

    public String toString() {
        return String.format("Fertilizer Cost: %d\nLabour Cost: %d\nWater Cost: %d\nTransportation Cost: %d\nFuel Cost", fertilizerCost, labourCost, waterCost, transportationCost, fuel);
    }
}

