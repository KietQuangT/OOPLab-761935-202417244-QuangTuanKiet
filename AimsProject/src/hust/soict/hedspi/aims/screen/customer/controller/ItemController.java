package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class ItemController {
    // Không còn TableView ở đây nữa nhé!
    private Media media;
    private Cart cart;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblCost;

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    // Hàm thiết lập dữ liệu
    public void setData(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");
        
        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false);
            HBox.setMargin(btnAddToCart, new Insets(0, 0, 0, 60));
        }
    }

    @FXML
    void btnAddToCartClicked(javafx.event.ActionEvent event) {
        try {
            // Lấy thẳng biến media ở đầu class để ném vào giỏ
            cart.addMedia(media); 
            
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Đã thêm '" + media.getTitle() + "' vào giỏ hàng!");
            alert.showAndWait();
            
        } catch (Exception e) {
            // Bắt lỗi LimitExceededException nếu giỏ đầy
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Lỗi giỏ hàng");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void btnPlayClicked(javafx.event.ActionEvent event) {
        try {
            // Lấy thẳng biến media ở đầu class ra để Play
            ((hust.soict.hedspi.aims.media.Playable) media).play();
            
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Media Player");
            alert.setHeaderText(null);
            alert.setContentText("▶ Đang phát: " + media.getTitle());
            alert.showAndWait();
            
        } catch (PlayerException e) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Lỗi phát Media");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage()); 
            alert.showAndWait();
        }
    }
}