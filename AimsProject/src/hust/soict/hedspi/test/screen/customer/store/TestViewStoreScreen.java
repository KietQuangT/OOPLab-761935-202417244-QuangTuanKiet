package hust.soict.hedspi.test.screen.customer.store;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.InvalidCostException;
import hust.soict.hedspi.aims.exception.InvalidLengthException;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.screen.customer.controller.ViewStoreController;
import hust.soict.hedspi.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;

    @Override
    public void start(Stage primaryStage) throws Exception {
    	final String STORE_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Store.fxml";
        
        // 1. Khởi tạo Controller với dữ liệu store
    	Cart cart = new Cart(); // Tạo thêm một giỏ hàng trống ban đầu
        ViewStoreController viewStoreController = new ViewStoreController(store, cart); // Truyền cả 2 vào
        
        // 2. Load FXML và gán controller đã có sẵn
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
        fxmlLoader.setController(viewStoreController);
        
        Parent root = fxmlLoader.load();
        
        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        
        // Thêm một số item mẫu vào Store để test giao diện
        // Lưu ý: Các tham số truyền vào (Title, Category, Cost...) phụ thuộc vào constructor bạn đã viết ở các bài lab trước.
        
        DigitalVideoDisc dvd1=null;
        DigitalVideoDisc dvd2=null; 
        DigitalVideoDisc dvd3=null;
        Book book2=null;
        Book book1=null;
        DigitalVideoDisc dvd4=null;
		try {
			dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
			dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);
			dvd3 = new DigitalVideoDisc("Aladdin", "Animation", 18.99f);
			book1 = new Book("The Valley of Fear", "Detective", 20.00f);
			book2 = new Book("A Living Mystery", "Mystery", 29.50f);
			dvd4 = new DigitalVideoDisc("Spider Man", "Action", "Sam Raimi", 121, 25.00f);
		} catch (InvalidCostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvalidLengthException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        store.addMedia(dvd1);
        
        
        store.addMedia(dvd2);
        
       
        store.addMedia(dvd3);
        
    
        store.addMedia(book1);
        
        
        store.addMedia(book2);
         
        store.addMedia(dvd4);
        
        // Khởi chạy ứng dụng JavaFX
        launch(args);
    }
}
