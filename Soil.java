package crop_management_system.sys;

public class Soil {
    Clay Obj=new Clay();
    Barren Obj1= new Barren();
    Healthy Obj2=new Healthy();

    Soil(int i) {
        if(i ==1) {
            //CLay
            Obj.WaterLevel(66);
            Obj.PH(10);
            Obj.Nitrogen(33);
            Obj.Display();
        }
        else if(i ==2) {
            //Barren
            Obj1.WaterLevel(10);
            Obj1.PH(5);
            Obj1.Nitrogen(12);
            Obj1.Display();
        }
        else if(i==3) {
            //Healthy
            Obj2.WaterLevel(50);
            Obj2.PH(8);
            Obj2.Nitrogen(81);
        }
        else {
            while(i<=0||i>3) {
                System.out.print("Invalid input");
                //we will take the input again cuz for some reason user idiot ko samaj nai aye pehli dafa mei
            }
        }
    }
}