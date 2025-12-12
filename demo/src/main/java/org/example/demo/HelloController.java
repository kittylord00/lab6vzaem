package org.example.demo;

import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML private Button btnAdd;
    @FXML private Button btnDelete;
    @FXML private Button btnEdit;
    @FXML private Button btnSearch;

    @FXML private TextField txtSearch;

    @FXML private TableView<Person> tableView;
    @FXML private TableColumn<Person, String> columnPIP;
    @FXML private TableColumn<Person, String> columnPhone;

    @FXML private Label labelCount;

    private CollectionAddressBook addressBookImpl = new CollectionAddressBook();

    @FXML
    public void initialize() {
        columnPIP.setCellValueFactory(new PropertyValueFactory<Person,String>("pip"));
        columnPhone.setCellValueFactory(new PropertyValueFactory<Person,String>("phone"));

        addressBookImpl.fillTestData();
        tableView.setItems(addressBookImpl.getPersonList());

        addressBookImpl.getPersonList().addListener((ListChangeListener<Person>) change -> updateCountLabel());

        updateCountLabel();
    }

    private void updateCountLabel() {
        labelCount.setText("Кількість записів: " + addressBookImpl.getPersonList().size());
    }


    @FXML
    void openNewWindow(ActionEvent event) {
        try {
            FXMLLoader mainLoader = new FXMLLoader(HelloApplication.class.getResource("edit.fxml"));
            Scene mainScene = new Scene(mainLoader.load(), 600, 200);

            EditController editController = mainLoader.getController();

            Person selectedPerson = tableView.getSelectionModel().getSelectedItem();

            if (selectedPerson != null) {
                editController.setPerson(selectedPerson);
            }

            Stage stage = new Stage();
            stage.setTitle("Edit!");
            stage.setScene(mainScene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());
            stage.showAndWait();

            tableView.refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void addPerson(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("edit.fxml"));
            Scene scene = new Scene(loader.load(), 600, 200);

            EditController editController = loader.getController();


            Person newPerson = new Person("", "");
            editController.setPerson(newPerson);

            Stage stage = new Stage();
            stage.setTitle("Add New Person");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());
            stage.showAndWait();


            if (newPerson.getPip() != null && !newPerson.getPip().isEmpty()) {
                addressBookImpl.getPersonList().add(newPerson);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deletePerson(ActionEvent event) {
        Person selectedPerson = tableView.getSelectionModel().getSelectedItem();

        if (selectedPerson == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Оберіть запис для видалення!");
            alert.showAndWait();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete");
        confirm.setHeaderText("Підтвердіть видалення");
        confirm.setContentText("Ви впевнені, що хочете видалити " + selectedPerson.getPip() + "?");

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                addressBookImpl.getPersonList().remove(selectedPerson);
            }
        });
    }


    @FXML
    void openNewWindowOtherLabs() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/org/example/demo/1.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            stage.setTitle("Other Labs");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnSearch.getScene().getWindow());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void new_Alert(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete");
        alert.setHeaderText("Confirmation:");
        alert.setContentText("Deleting may change the order of people in your Address Book!");
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("my.css").toExternalForm());
        alert.showAndWait();
    }

    @FXML
    void search(ActionEvent event) {
        System.out.println(".!.");
    }

    @FXML
    void opensNewWindow() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("test.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 800, 400);
            stage.setTitle("Test");
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnAdd.getScene().getWindow());

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}