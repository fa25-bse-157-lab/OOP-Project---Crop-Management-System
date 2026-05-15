package crop_management_system.sys;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.control.TextField ;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // page1
        GridPane grid = new GridPane();
        //stage.setPadding(new inset(10, 10, 100);


        Label text = new Label("Login Page");
        Label userLabel = new Label("User Name: admin\nPass Word: 123");
        Label wrong = new Label("");
        TextField tf = new TextField("");
        TextField TF = new TextField("");


        Button button = new Button("Next");

        VBox root1 = new VBox(text, userLabel, tf, TF, wrong, button);
        //root1.setPadding(new inset(10,10,10,10));
        Scene scene1 = new Scene(root1, 500, 500);


        stage.setTitle("Crop Management System");
        stage.setScene(scene1);


        // page2
        Label LB = new Label("Type Soil\n1.MUDDY\n2.Barren\n3.Healthy");
        TextField tf2 = new TextField("");
        Button options = new Button("Submit");
        Label output = new Label();
        Button bt = new Button("Next");

        VBox root2 = new VBox(LB, tf2, options, output, bt);
        Scene scene2 = new Scene(root2, 500, 500);


        //Page 3
        Label lab = new Label("Suggestions For Crops");
        Label CropLabel = new Label();
        TextField choice = new TextField();
        Button next = new Button("Next");
        Button NP = new Button("Next page");

        VBox vb = new VBox(lab, CropLabel, choice, next, NP);
        Scene scene3 = new Scene(vb, 500, 500);

        //Scene 4
        Label price = new Label("Cost :");
        Label dis = new Label("");
        VBox layout = new VBox(price, dis);
        Scene scene4 = new Scene(layout, 500, 500);


        // -------- NAVIGATION --------
        button.setOnAction(e -> {
            if (tf.getText().equals("admin") && TF.getText().equals("123")) {

                stage.setScene(scene2);
            } else {
                wrong.setText("Invalid username or password entered.");
            }
        });


        // -------- LOGIC (CORRECT WAY) --------
        options.setOnAction(e -> {

            int option = Integer.parseInt(tf2.getText());
            Soil ObJ = new Soil(option);

            if (option == 1) {
                Clay Obj = new Clay();
                output.setText(ObJ.Obj.Display());
                CropLabel.setText("1.Rice\n2.Millet");
            } else if (option == 2) {
                Barren Obj1 = new Barren();
                output.setText(ObJ.Obj1.Display());
                CropLabel.setText("3.Carrot\n4.Potato");
            } else if (option == 3) {
                Healthy Obj2 = new Healthy();
                output.setText(ObJ.Obj2.Display());
                CropLabel.setText("5.Wheat\n6.Millet");
            } else {
                output.setText("Invalid option");
            }
        });

        //Page 3
        bt.setOnAction(e -> {
            stage.setScene(scene3);
        });

        next.setOnAction(e -> {
            int s = Integer.parseInt(choice.getText());
            if (s == 1) {
                Crop RC = new Rice();
                Rice Rc = new Rice();

                lab.setText(RC.string());
                CropLabel.setText("");
                dis.setText(Rc.cp.toString());
            } else if (s == 2) {
                Crop MT = new Millet();
                Millet Mt = new Millet();

                lab.setText(MT.string());
                CropLabel.setText("");
                dis.setText(Mt.cp.toString());
            } else if (s == 3) {
                Crop CT = new Carrot();
                Carrot Ct = new Carrot();

                lab.setText(CT.string());
                CropLabel.setText("");
                dis.setText(Ct.cp.toString());
            } else if (s == 4) {
                Crop PT = new Potato();
                Potato Pt = new Potato();

                lab.setText(PT.string());
                CropLabel.setText("");
                dis.setText(Pt.cp.toString());
            } else if (s == 5) {
                Crop WT = new Wheat();
                Wheat Wt = new Wheat();
                lab.setText(WT.string());
                CropLabel.setText("");
                dis.setText(Wt.cp.toString());
            } else if (s == 6) {
                Crop MT = new Millet();
                Millet Mt = new Millet();

                lab.setText(MT.string());
                CropLabel.setText("");
                dis.setText(Mt.cp.toString());
            }
        });

        NP.setOnAction(e -> {
            stage.setScene(scene4);
        });


        // -------- START --------
        stage.show();
    }

    public static void main(String[] args){
        launch();
    }
}
