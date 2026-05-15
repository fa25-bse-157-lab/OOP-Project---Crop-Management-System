package crop_management_system.sys;

class Barren extends SoilType {
    public void WaterLevel(int WaterLevel)
    {
        this.WaterLevel=WaterLevel;
    }
    public void PH(int PH)
    {
        this.PH=PH;
    }
    public void Nitrogen(int Nitrogen)
    {
        this.Nitrogen=Nitrogen;
    }

    public  String Display() {
        String s;
        s=String.format( "The soil is Barren\nThe PH is %.2f\nWaterLevel %.2f\nNitrogen percentade %.2f",PH,WaterLevel,Nitrogen);
        return s;
    }
}