package crop_management_system.sys;

public class Potato extends Crop {
    CropPrice cp = new CropPrice(75,250,50,65,100);


    //CONSTRUCTORS
    Potato(){
        this("Potato");
    }
    Potato(String cropName){
        this(cropName, 100.00);
    }
    Potato(String cropName, double cropPrice){
        this(cropName, cropPrice, Season.WINTER);
    }
    Potato(String cropName, double cropPrice, Season growthSeason){
        this(cropName, cropPrice, growthSeason, 110);
    }
    Potato(String cropName, double cropPrice, Season growthSeason, int growthTime){
        super(cropName, cropPrice, growthSeason, growthTime);
    }
}