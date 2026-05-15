package crop_management_system.sys;

public abstract class Crop {
    //ATTRIBUTES
    private String cropName;
    private double cropPrice;
    private Season growthSeason;
    private int growthTime;

    //CONSTRUCTOR
    Crop(String cropName, double cropPrice, Season growthSeason, int growthTime) {
        this.cropName = cropName;
        this.cropPrice = cropPrice;
        this.growthSeason = growthSeason;
        this.growthTime = growthTime;
    }

    //SETTERS
    public void setCropName(String cropName){
        this.cropName = cropName;
    }
    public void setCropPrice(double cropPrice){
        this.cropPrice = cropPrice;
    }
    public void setGrowthSeason(Season growthSeason){
        this.growthSeason = growthSeason;
    }
    public void setGrowthTime(int growthTime){
        this.growthTime = growthTime;
    }

    //GETTERS
    public String getCropName(){
        return this.cropName;
    }
    public Season getGrowthSeason(){
        return this.growthSeason;
    }
    public double getCropPrice(){
        return this.cropPrice;
    }
    public int getGrowthTime(){
        return this.growthTime;
    }

    //toString() METHOD
    public String string() {
        return String.format("Crop Name: %s\nCrop Price: %s\nGrowth Season: %s\nGrowth Time: %d days", cropName, cropPrice, growthSeason, growthTime);
    }
}




