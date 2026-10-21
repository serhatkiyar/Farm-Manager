package cysapi.controllers.animals;

import cysapi.models.animals.Animal;
import cysapi.models.farm.Barn;
import cysapi.models.farm.Farm;
import cysapi.services.AlertService;
import cysapi.services.BarnService;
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
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class AnimalTransferController implements Initializable {
    Farm farm = Farm.getInstance();

    @FXML
    private TextField earringNumberTextField;
    @FXML
    private ChoiceBox<String> targetBarnChoiceBox;
    @FXML
    private Button cancelButton;
    @FXML
    VBox animalCard;

    private AnimalViewController animalViewController;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Farm farm = Farm.getInstance();
        List<String> barnNames = farm.getBarns().stream()
                .map(Barn::getName)
                .collect(Collectors.toList());
        targetBarnChoiceBox.getItems().addAll(barnNames);
        targetBarnChoiceBox.setStyle("-fx-font-size: 16");

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/animals/AnimalView.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        animalCard.getChildren().add(root);
        animalViewController = loader.getController();

        earringNumberTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 10) {
                earringNumberTextField.setText(oldValue);
            } else {
                earringNumberTextField.setText(newValue.toUpperCase());
            }
        });
    }

    @FXML
    public void findAnimal() {
        String earringNumber = earringNumberTextField.getText().trim();
        if (!ValidationService.validateEarringNumber(earringNumber)) {
            earringNumberTextField.clear();
            return;
        }
        List<Animal> animalList = SearchService.searchWithEarringNumber(farm.getAllAnimals(), earringNumber);
        if (animalList.isEmpty()) {
            AlertService.showAlert("Hata", "Girilen küpe numarasına sahip bir hayvan bulunamadı.");
            return;
        }
        animalViewController.loadData(animalList.get(0));
    }

    @FXML
    public void transferButtonClick() {
        Animal transferAnimal = null;
        String earringNumber = earringNumberTextField.getText().trim();
        String targetBarnName = targetBarnChoiceBox.getValue();

        if (!ValidationService.validateEarringNumber(earringNumber)) {
            earringNumberTextField.clear();
            return;
        }

        if (targetBarnName == null || targetBarnName.isEmpty()) {
            AlertService.showAlert("Hata", "Lütfen hedef ağılı seçiniz!");
            return;
        }

        Barn targetBarn = farm.findBarn(targetBarnName);
        if (targetBarn == null) {
            AlertService.showAlert("Hata", "Hedef ağıl bulunamadı!");
            return;
        }

        for (Barn barn : farm.getBarns()) {
            Optional<Animal> foundAnimal = barn.getAnimals().stream()
                    .filter(animal -> animal.getEarringNumber().equals(earringNumber))
                    .findFirst();

            if (foundAnimal.isPresent()) {
                transferAnimal = foundAnimal.get();
                break;
            }
        }

        if (transferAnimal == null) {
            AlertService.showAlert("Hata", "Girilen küpe numarasına sahip bir hayvan bulunamadı!");
            return;
        }

        Barn sourceBarn = transferAnimal.getBarnLocation();
        if (sourceBarn != null && sourceBarn.equals(targetBarn)) {
            AlertService.showAlert("Uyarı", "Hayvan zaten seçilen ağılda bulunuyor!");
            return;
        }

        if (BarnService.addAnimalToBarn(targetBarn, transferAnimal)) {
            if (sourceBarn != null) {
                BarnService.removeAnimalFromBarn(sourceBarn, transferAnimal.getEarringNumber());
            }
            transferAnimal.setBarnLocation(targetBarn);
            AlertService.showAlert("Başarılı", "Hayvan " + targetBarn.getName() + " ağılına başarıyla transfer edildi!");
            cancelButtonClick();
        } else {
            AlertService.showAlert("Hata", "Hedef ağıl kapasitesi dolu!");
        }
    }

    @FXML
    public void cancelButtonClick() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
}
