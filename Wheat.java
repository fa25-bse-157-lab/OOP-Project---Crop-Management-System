package crop_management_system.sys;

public class Wheat extends Crop {
    CropPrice cp = new CropPrice(100,66,55,44,33);
    //CONSTRUCTORS
    Wheat(){
        this("Wheat");
    }
    Wheat(String cropName){
        this(cropName, 95.00);
    }
    Wheat(String cropName, double cropPrice){
        this(cropName, cropPrice, Season.WINTER);
    }
    Wheat(String cropName, double cropPrice, Season growthSeason){
        this(cropName, cropPrice, growthSeason, 120);
    }
    Wheat(String cropName, double cropPrice, Season growthSeason, int growthTime) {
        super(cropName, cropPrice, growthSeason, growthTime);
    }
}