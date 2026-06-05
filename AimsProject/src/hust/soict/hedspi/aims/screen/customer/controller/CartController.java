package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.MediaNotInListException;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.store.Store;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CartController {
	@FXML
    private TextField tfFilter;
	private javafx.collections.transformation.FilteredList<Media> filteredList;
    @FXML
    private RadioButton radioBtnFilterId;
    @FXML
    private javafx.scene.control.Label costLabel;
    @FXML
    private RadioButton radioBtnFilterTitle;
    @FXML
    private Button btnPlay;

    @FXML
    private Button btnRemove;
    // Khai báo các thành phần giao diện FXML
    @FXML
    private TableView<Media> tblMedia;

    @FXML
    private TableColumn<Media, Integer> colMediaId;

    @FXML
    private TableColumn<Media, String> colMediaTitle;

    @FXML
    private TableColumn<Media, String> colMediaCategory;

    @FXML
    private TableColumn<Media, Float> colMediaCost;

    private Cart cart;
    private Store store; // Thêm biến store

    // Constructor mới nhận cả 2 tham số
    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }
    @FXML
    public void initialize() {
        // Dạy cho các cột biết phải lấy thuộc tính nào từ class Media
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));
    
     // Khởi tạo FilteredList bọc lấy danh sách gốc (ban đầu cho phép hiển thị tất cả -> return true)
        if (cart.getItemsOrdered() != null) {
            filteredList = new javafx.collections.transformation.FilteredList<>(cart.getItemsOrdered(), p -> true);
            tblMedia.setItems(filteredList); // Gắn túi lọc vào bảng thay vì danh sách gốc
        }
     // Ẩn 2 nút đi khi mới mở màn hình (vì lúc này chưa chọn gì cả)
        btnPlay.setVisible(false);
        btnRemove.setVisible(false);

        // Gắn "máy nghe lén" vào cái bảng
        tblMedia.getSelectionModel().selectedItemProperty().addListener(
            new javafx.beans.value.ChangeListener<Media>() {
                @Override
                public void changed(javafx.beans.value.ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
                    // Mỗi khi click chọn một dòng mới, gọi hàm này để bật/tắt nút
                    updateButtonBar(newValue);
                }
            }
        );
     // Lắng nghe sự thay đổi khi người dùng gõ phím vào ô Filter
        tfFilter.textProperty().addListener(new javafx.beans.value.ChangeListener<String>() {
            @Override
            public void changed(javafx.beans.value.ObservableValue<? extends String> observable, String oldValue, String newValue) {
                showFilteredMedia(newValue);
            }
        });
     // Khởi tạo giá trị ban đầu
        costLabel.setText(cart.totalCost() + " $");

        // Lắng nghe sự thay đổi của giỏ hàng để cập nhật giá
        cart.getItemsOrdered().addListener(new javafx.collections.ListChangeListener<Media>() {
            @Override
            public void onChanged(Change<? extends Media> c) {
                costLabel.setText(cart.totalCost() + " $");
            }
        });
    }
 // Hàm xử lý logic ẩn/hiện nút
    void updateButtonBar(Media media) {
        if (media == null) {
            // Nếu không chọn gì cả (hoặc unselect) -> Ẩn cả 2
            btnPlay.setVisible(false);
            btnRemove.setVisible(false);
        } else {
            // Có chọn một món đồ -> Bật nút Xóa lên trước
            btnRemove.setVisible(true);
            
            // Kiểm tra xem món đồ đó có phải là đĩa phim/nhạc (Playable) không
            if (media instanceof hust.soict.hedspi.aims.media.Playable) {
                btnPlay.setVisible(true); // Là đĩa thì cho hiện nút Play
            } else {
                btnPlay.setVisible(false); // Sách thì giấu nút Play đi
            }
        }
    }
    @FXML
    void btnRemovePressed(javafx.event.ActionEvent event) {
        // Lấy ra món đồ (Media) mà bạn đang click chọn trên bảng
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        
        // Gọi hàm xóa món đồ đó khỏi giỏ hàng (hàm này bạn đã viết trong class Cart)
        try {
			cart.removeMedia(media);
		} catch (MediaNotInListException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
 // Hàm thực hiện việc lọc dữ liệu
    void showFilteredMedia(String filter) {
        filteredList.setPredicate(media -> {
            // Nếu ô tìm kiếm trống rỗng -> Hiển thị tất cả
            if (filter == null || filter.isEmpty()) {
                return true;
            }

            // Nếu đang chọn nút "Lọc theo ID"
            if (radioBtnFilterId.isSelected()) {
                // Ép ID thành chuỗi để so sánh xem có chứa cụm từ gõ vào không
                return String.valueOf(media.getId()).contains(filter);
            } 
            // Nếu đang chọn nút "Lọc theo Title"
            else if (radioBtnFilterTitle.isSelected()) {
                // Đưa cả 2 về chữ thường (toLowerCase) để tìm kiếm không phân biệt hoa/thường
                return media.getTitle().toLowerCase().contains(filter.toLowerCase());
            }

            return false;
        });
    }
    @FXML
    void btnViewStorePressed(javafx.event.ActionEvent event) {
        try {
            final String STORE_FXML_FILE_PATH = "/hust/soict/hedspi/aims/screen/customer/view/Store.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
            
            // Truyền ngược lại store và cart cho ViewStoreController
            fxmlLoader.setController(new ViewStoreController(store, cart));
            javafx.scene.Parent root = fxmlLoader.load();
            
            javafx.stage.Stage stage = (javafx.stage.Stage)((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root));
            stage.setTitle("Store");
            stage.show();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void btnPlayPressed(javafx.event.ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) {
            try {
                // Ép kiểu sang Playable để gọi hàm play()
                ((hust.soict.hedspi.aims.media.Playable) media).play();
                
                // Nếu play thành công, hiện Popup xanh
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                alert.setTitle("Media Player");
                alert.setHeaderText(null);
                alert.setContentText("▶ Đang phát: " + media.getTitle());
                alert.showAndWait();
                
            } catch (PlayerException e) {
                // Nếu đĩa bị lỗi độ dài (bắt được bom), hiện Popup đỏ chót!
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alert.setTitle("Lỗi phát Media");
                alert.setHeaderText(null);
                alert.setContentText(e.getMessage()); // In ra nguyên nhân lỗi
                alert.showAndWait();
            }
        }
    }

    @FXML
    void btnPlaceOrderPressed(javafx.event.ActionEvent event) {
        if (cart.getItemsOrdered().isEmpty()) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Lỗi đặt hàng");
            alert.setHeaderText(null);
            alert.setContentText("Giỏ hàng của bạn đang trống! Hãy mua thêm đồ nhé.");
            alert.showAndWait();
        } else {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Đặt hàng thành công");
            alert.setHeaderText(null);
            alert.setContentText("Cảm ơn bạn! Đơn hàng trị giá " + cart.totalCost() + " $ đã được xác nhận.");
            alert.showAndWait();
            
            // Thanh toán xong thì làm trống giỏ hàng
            cart.empty();
        }
    }
}