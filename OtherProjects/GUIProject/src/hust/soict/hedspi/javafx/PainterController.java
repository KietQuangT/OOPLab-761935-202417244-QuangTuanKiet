package hust.soict.hedspi.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    // KHAI BÁO THÊM 2 NÚT RADIO BUTTON VỪA TẠO
    @FXML
    private RadioButton penRadioButton;

    @FXML
    private RadioButton eraserRadioButton;

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        // KIỂM TRA MÀU MỰC: NẾU ĐANG CHỌN PEN THÌ MÀU ĐEN, NẾU CHỌN ERASER THÌ MÀU TRẮNG
        Color paintColor;
        if (penRadioButton.isSelected()) {
            paintColor = Color.BLACK;
        } else {
            paintColor = Color.WHITE;
        }

        // VẼ HÌNH TRÒN VỚI MÀU MỰC TƯƠNG ỨNG
        Circle newCircle = new Circle(
                event.getX(),
                event.getY(),
                4,
                paintColor
        );
        drawingAreaPane.getChildren().add(newCircle);
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}