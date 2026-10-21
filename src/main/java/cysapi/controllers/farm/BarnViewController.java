package cysapi.controllers.farm;

import cysapi.models.animals.Animal;
import cysapi.models.farm.Barn;
import cysapi.models.farm.Farm;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class BarnViewController implements Initializable {
    @FXML
    private Label barnName;
    @FXML
    private Label barnNameInfoLabel;
    @FXML
    private Label occupancyLabel;
    @FXML
    private Label capacityLabel;
    @FXML
    private Label cowCountLabel;
    @FXML
    private Label sheepCountLabel;
    @FXML
    private Label goatCountLabel;
    @FXML
    private Label healthyCountLabel;
    @FXML
    private Label pregnantCountLabel;
    @FXML
    private Label infectionCountLabel;

    @FXML
    private TableColumn<Animal, String> earringNumberColumn;
    @FXML
    private TableColumn<Animal, String> genusColumn;
    @FXML
    private TableColumn<Animal, String> genderColumn;
    @FXML
    private TableColumn<Animal, String> healthStatusColumn;
    @FXML
    private TableColumn<Animal, Double> weightColumn;

    @FXML
    private TableView<Animal> barnTable;
    private Barn barn;


    public void getBarn(String barn) {
        this.barn = Farm.getInstance().findBarn(barn);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (barn != null) {
            load();
        }
    }

    public void load() {
        barnName.setText(barn.getName());
        ArrayList<Animal> animals = barn.getAnimals();
        double ratio = barn.getCapacity() > 0 ? ((double) barn.getBarnSize() / barn.getCapacity()) * 100.0 : 0.0;

        if (barnNameInfoLabel != null) {
            barnNameInfoLabel.setText("Ağıl İsmi: " + barn.getName());
        }
        if (occupancyLabel != null) {
            occupancyLabel.setText(String.format("Doluluk Oranı: %%%.0f", ratio));
        }
        if (capacityLabel != null) {
            capacityLabel.setText("Kapasite: " + barn.getBarnSize() + " / " + barn.getCapacity());
        }
        if (cowCountLabel != null) {
            long cows = animals.stream().filter(a -> "İnek".equalsIgnoreCase(a.getGenus())).count();
            cowCountLabel.setText("İnek: " + cows);
        }
        if (sheepCountLabel != null) {
            long sheep = animals.stream().filter(a -> "Koyun".equalsIgnoreCase(a.getGenus())).count();
            sheepCountLabel.setText("Koyun: " + sheep);
        }
        if (goatCountLabel != null) {
            long goats = animals.stream().filter(a -> "Keçi".equalsIgnoreCase(a.getGenus())).count();
            goatCountLabel.setText("Keçi: " + goats);
        }
        if (healthyCountLabel != null) {
            long healthy = animals.stream().filter(a -> "Sağlıklı".equalsIgnoreCase(a.getHealthStatus())).count();
            healthyCountLabel.setText("Sağlıklı: " + healthy);
        }
        if (pregnantCountLabel != null) {
            long pregnant = animals.stream().filter(a -> "Gebe".equalsIgnoreCase(a.getHealthStatus())).count();
            pregnantCountLabel.setText("Gebe: " + pregnant);
        }
        if (infectionCountLabel != null) {
            long infected = animals.stream().filter(a -> "Enfeksiyon".equalsIgnoreCase(a.getHealthStatus())).count();
            infectionCountLabel.setText("Enfeksiyon: " + infected);
        }

        setupTableColumns();
        updateTableData();
    }

    private void setupTableColumns() {
        earringNumberColumn.setCellValueFactory(new PropertyValueFactory<>("earringNumber"));
        genusColumn.setCellValueFactory(new PropertyValueFactory<>("genus"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        healthStatusColumn.setCellValueFactory(new PropertyValueFactory<>("healthStatus"));
        weightColumn.setCellValueFactory(new PropertyValueFactory<>("weight"));
    }

    private void updateTableData() {
        ArrayList<Animal> animals = barn.getAnimals();
        ObservableList<Animal> animalsList = FXCollections.observableArrayList(animals);
        barnTable.getItems().clear();
        barnTable.setItems(animalsList);
    }
}
