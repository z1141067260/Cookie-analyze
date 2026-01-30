package com.analyze.cookie.controller;

import com.analyze.cookie.HelloApplication;
import com.analyze.cookie.entity.FileEntity;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private TextField centerText;

    @FXML
    private VBox upload;

    @FXML
    private TableView tableView;

    @FXML
    private TableColumn<FileEntity, String> fileName;

    @FXML
    private TableColumn<FileEntity, String> filePath;

    @FXML
    private TableColumn<FileEntity, String> fileSize;

    @FXML
    private TableColumn<FileEntity, String> fileTime;

    @FXML
    private TableColumn<FileEntity, String> fileType;

    @FXML
    private TableColumn<FileEntity, String> fileStatus;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fileName.setCellValueFactory(new PropertyValueFactory<>("fileName"));
        filePath.setCellValueFactory(new PropertyValueFactory<>("filePath"));
        fileSize.setCellValueFactory(new PropertyValueFactory<>("fileSize"));
        fileTime.setCellValueFactory(new PropertyValueFactory<>("fileTime"));
        fileType.setCellValueFactory(new PropertyValueFactory<>("fileType"));
        fileStatus.setCellValueFactory(new PropertyValueFactory<>("fileStatus"));

        ChangeListener<TableRow> changeListener = (observable, oldValue, newValue) -> {
            System.out.println("TableView changed");
        };
        tableView.getSelectionModel().selectedItemProperty().addListener(changeListener);
    }

    @FXML
    protected void onUpload(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("选择");
        DialogPane dialogPane = alert.getDialogPane();
        centerText = new TextField("gggggg");
        Button button = new Button("请选择文件");
        button.setOnAction(event -> {
            onHelloButtonClick();
        });
        HBox hBox = new HBox(centerText, button);
        dialogPane.setContent(hBox);
        Optional result = alert.showAndWait();
        if(result.isPresent()){
            if(result.get() == ButtonType.OK){
                System.out.println(centerText.getText());
                FileEntity fileEntity = new FileEntity(centerText.getText(), "1", "1", "1", "1", "1");
                ObservableList<FileEntity> items = tableView.getItems();
                if(items == null){
                    items = FXCollections.observableArrayList();
                }
                items.add(fileEntity);
                tableView.setItems(items);
            }
        }
    }

    @FXML
    protected void onDownload() {

    }

    @FXML
    protected void onHelloButtonClick() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("打开文件");
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("所有文件 (*.*)", "*.*");
        fileChooser.getExtensionFilters().add(extFilter);
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null) {
            centerText.setText(file.getAbsolutePath());
        }
    }
}