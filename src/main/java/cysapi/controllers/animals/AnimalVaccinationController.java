package cysapi.controllers.animals;

import cysapi.models.animals.Animal;
import cysapi.models.farm.Farm;
import cysapi.services.AlertService;
import cysapi.services.SearchService;
import cysapi.services.ValidationService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AnimalVaccinationController implements Initializable {
    @FXML
    private Button cancelButton;
    @FXML
    private Button vaccinationButton;
    @FXML
    private TextField earringNumber;
    @FXML
    private ChoiceBox<String> vaccinationChoiceBox;
    @FXML
    private VBox animalCard;

    private AnimalViewController animalViewController;

    @FXML
    public void findAnimal() {
        String earringNumberInput = earringNumber.getText().trim();
        if (!ValidationService.validateEarringNumber(earringNumberInput)) {
            earringNumber.clear();
            return;
        }
        List<Animal> animals = SearchService.searchWithEarringNumber(Farm.getInstance().getAllAnimals(), earringNumberInput);
        if (animals.isEmpty()) {
            AlertService.showAlert("Hata", "Girilen küpe numarasına sahip bir hayvan bulunamadı.");
            return;
        }
        animalViewController.loadData(animals.get(0));
    }

    @FXML
    public void vaccinationButtonClick() {
        String earringNumberInput = earringNumber.getText().trim();
        if (!ValidationService.validateEarringNumber(earringNumberInput)) {
            earringNumber.clear();
            return;
        }

        String vaccination = vaccinationChoiceBox.getValue();
        if (vaccination == null || vaccination.isEmpty()) {
            showAlert("Hata", "Aşı seçimi yapmanız gerekmektedir!");
            return;
        }

        Farm farm = Farm.getInstance();
        List<Animal> animals = SearchService.searchWithEarringNumber(farm.getAllAnimals(), earringNumberInput);
        if (animals.isEmpty()) {
            showAlert("Hata", "Girilen küpe numarasına sahip bir hayvan bulunamadı!");
            return;
        }

        Animal animal = animals.get(0);
        animal.addVaccination(vaccination);
        showAlert("Başarılı", animal.getEarringNumber() + " küpe numaralı hayvana " + vaccination + " aşısı kaydedildi.");
        cancelButtonClick();
    }

    @FXML
    public void cancelButtonClick() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        AlertService.showAlert(title, message);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        vaccinationChoiceBox.getItems().addAll("Şap", "Bruselloz", "Enterotoksemi", "Şarbon", "Tetanoz");
        vaccinationChoiceBox.setStyle("-fx-font-size: 16");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/animals/AnimalView.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        animalCard.getChildren().add(root);
        animalViewController = loader.getController();

        earringNumber.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 10) {
                earringNumber.setText(oldValue);
            } else {
                earringNumber.setText(newValue.toUpperCase());
            }
        });
    }
}
