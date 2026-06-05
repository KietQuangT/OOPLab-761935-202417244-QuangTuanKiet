package hust.soict.hedspi.aims.screen.customer.controller;

import java.io.IOException;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.store.Store;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

public class ViewStoreController {
	@FXML
	private GridPane gridPane; // Đảm bảo bạn đã khai báo biến này khớp với fx:id trong file FXML
	private Store store;
    private Cart cart; // Thêm biến cart

    // Constructor mới nhận cả 2 tham số
    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }
	@FXML
	public void initialize() {
	    // ĐƯỜNG DẪN NÀY PHẢI ĐÚNG VỚI VỊ TRÍ FILE Item.fxml CỦA BẠN TRONG THƯ MỤC SRC
		final String ITEM_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Item.fxml";
	    
	    int column = 0;
	    int row = 1;
	    
	    // Giả sử store đã được khởi tạo và có danh sách items
	    for (int i = 0; i < store.getItemsInStore().size(); i++) {
	        try {
	            FXMLLoader fxmlLoader = new FXMLLoader();
	            fxmlLoader.setLocation(getClass().getResource(ITEM_FXML_FILE_PATH));
	            
	            // Khởi tạo Controller cho item
	            ItemController itemController = new ItemController();
	            fxmlLoader.setController(itemController);
	            
	            AnchorPane anchorPane = fxmlLoader.load();
	            
	         // Sửa dòng cũ thành dòng này:
	            itemController.setData(store.getItemsInStore().get(i), cart);
	            
	            // Logic sắp xếp: mỗi hàng có 3 cột
	            if (column == 3) {
	                column = 0;
	                row++;
	            }
	            
	            gridPane.add(anchorPane, column++, row);
	            GridPane.setMargin(anchorPane, new Insets(20, 10, 10, 10));
	            
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}
	@FXML
    void btnViewCartPressed(javafx.event.ActionEvent event) {
        try {
            // Đường dẫn FXML chuẩn
            final String CART_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Cart.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(CART_FXML_FILE_PATH));
            
            // Khởi tạo CartController mới với 2 tham số chia sẻ
            fxmlLoader.setController(new CartController(store, cart));
            javafx.scene.Parent root = fxmlLoader.load();
            
            // Lấy ra Stage (cửa sổ) hiện tại và đổi Scene (màn hình)
            javafx.stage.Stage stage = (javafx.stage.Stage)((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root));
            stage.setTitle("Cart");
            stage.show();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
