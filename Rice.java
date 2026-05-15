package crop_management_system.sys;

public class Rice extends Crop {
    CropPrice cp = new CropPrice(100,23,76,32,66);


    //CONSTRUCTORS
    Rice(){
        this("Rice");
    }
    Rice(String cropName){
        this(cropName, 140.00);
    }
    Rice(String cropName, double cropPrice){
        this(cropName, cropPrice, Season.MONSOON);
    }
    Rice(String cropName, double cropPrice, Season growthSeason){
        this(cropName, cropPrice, growthSeason, 150);
    }
    Rice(String cropName, double cropPrice, Season growthSeason, int growthTime){
        super(cropName, cropPrice, growthSeason, growthTime);
    }
}