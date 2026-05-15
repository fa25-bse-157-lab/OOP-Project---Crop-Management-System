package crop_management_system.sys;

public abstract class SoilType {
    protected double WaterLevel;
    protected double PH;
    protected double Nitrogen;

    public abstract void PH(int PH);
    public abstract void WaterLevel(int WaterLevel);
    public abstract void Nitrogen(int Nitrogen);
    public abstract String Display();
}