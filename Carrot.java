package crop_management_system.sys;

public class Carrot extends Crop {
    //CONSTRUCTORS
    CropPrice cp = new CropPrice(100,23,76,32,66);
    Carrot(){
        this("Carrot");
    }
    Carrot(String cropName){
        this(cropName, 120.00);
    }
    Carrot(String cropName, double cropPrice){
        this(cropName, cropPrice, Season.SPRING);
    }
    Carrot(String cropName, double cropPrice, Season growthSeason){
        this(cropName, cropPrice, growthSeason, 75);
    }
    Carrot(String cropName, double cropPrice, Season growthSeason, int growthTime){
        super(cropName, cropPrice, growthSeason, growthTime);
    }
}