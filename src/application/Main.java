package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
         try {
//               Load the Dashboard.fxml directly
             Parent root = FXMLLoader.load(getClass().getResource("/fxmlManager/Dashboard.fxml"));
             
             Scene scene = new Scene(root);
             primaryStage.setScene(scene);
             primaryStage.setTitle("Manager Dashboard");
             primaryStage.setMaximized(true);
             primaryStage.show();
         } catch (Exception e) {
             e.printStackTrace();
         }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
//
//		  try {
//		  	FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("/mainLayout/LayoutClient.fxml"));
//		  	Parent mainRoot = mainLoader.load();
//		  	controller.LayoutClientController mainController = mainLoader.getController();
//
//		  	FXMLLoader pageLoader = new FXMLLoader(getClass().getResource("/fxmlClient/Home.fxml"));
//		  	Parent homePage = pageLoader.load();
//		  	mainController.setContent(homePage);
//
//		  	primaryStage.setWidth(1400);
//		  	primaryStage.setHeight(900);
//		  	primaryStage.setMaximized(true);
//			
//		  	primaryStage.setScene(new Scene(mainRoot));
//		  	primaryStage.setTitle("Manager Yard");
//		  	primaryStage.show();
//		  } catch (Exception e) {
//		  	e.printStackTrace();
//		  }
//	  }
