package crop_management_system.sys;

public class Millet extends Crop {
    //CONSTRUCTORS
    CropPrice cp = new CropPrice(100,23,76,32,66);
    Millet(){
        this("Millet");
    }
    Millet(String cropName){
        this(cropName, 80.00);
    }
    Millet(String cropName, double cropPrice){
        this(cropName, cropPrice, Season.SUMMER);
    }
    Millet(String cropName, double cropPrice, Season growthSeason){
        this(cropName, cropPrice, growthSeason, 90);
    }
    Millet(String cropName, double cropPrice, Season growthSeason, int growthTime){
        super(cropName, cropPrice, growthSeason, growthTime);
    }
}