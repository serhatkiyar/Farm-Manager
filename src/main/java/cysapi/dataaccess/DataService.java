package cysapi.dataaccess;

import cysapi.models.animals.*;
import cysapi.models.farm.Barn;
import cysapi.models.farm.Farm;
import cysapi.services.BarnService;
import cysapi.services.FarmService;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class DataService {
    private static final Set<String> existingEarringNumbers = new HashSet<>();
    private static final Set<String> existingBarnNames = new HashSet<>();
    private static final String[] DEFAULT_BARNS = {"İnönü 1", "İnönü 2"};

    public static void readFromCSV(String barnName) throws IOException {
        File barnFile = new File("src/main/resources/data/farm/barns", barnName + ".txt");
        if (barnFile.exists()) {
            try (InputStream is = new FileInputStream(barnFile)) {
                readBarnFromStream(barnName, is);
            }
            return;
        }

        try (InputStream is = DataService.class.getResourceAsStream("/data/farm/barns/" + barnName + ".txt")) {
            if (is == null) {
                throw new FileNotFoundException("Hata: " + barnName + ".txt dosyası bulunamadı!");
            }
            readBarnFromStream(barnName, is);
        }
    }

    private static void readBarnFromStream(String barnName, InputStream inputStream) throws IOException {
        int counter = 0;
        if (existingBarnNames.contains(barnName)) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String firstLine = reader.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) {
                throw new IOException("Dosya formatı hatalı: İlk satır kapasiteyi içermiyor.");
            }

            int capacity;
            try {
                capacity = Integer.parseInt(firstLine.trim().replace("\uFEFF", ""));
            } catch (NumberFormatException e) {
                throw new IOException("Dosya formatı hatalı: İlk satır geçerli bir kapasite değeri içermiyor. (" + firstLine + ")");
            }

            Barn barn = new Barn(barnName, capacity);
            Farm farm = Farm.getInstance();
            FarmService.addBarnToFarm(farm, barn);
            existingBarnNames.add(barnName);

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String earringNumber = parts[0].trim();
                    String genus = parts[1].trim();
                    String gender = parts[2].trim();
                    String healthStatus = parts[3].trim();
                    String weightString = parts[4].trim();
                    double weight = Double.parseDouble(weightString);

                    if (!existingEarringNumbers.contains(earringNumber)) {
                        existingEarringNumbers.add(earringNumber);

                        Animal animal = null;
                        if (genus.equals(Genus.COW.getDisplayName())) {
                            animal = new Cow(weight, gender, healthStatus);
                        } else if (genus.equals(Genus.SHEEP.getDisplayName())) {
                            animal = new Sheep(weight, gender, healthStatus);
                        } else if (genus.equals(Genus.GOAT.getDisplayName())) {
                            animal = new Goat(weight, gender, healthStatus);
                        }

                        if (animal != null) {
                            animal.setBarnLocation(barn);
                            animal.setEarringNumber(earringNumber);
                            BarnService.addAnimalToBarn(barn, animal);
                            counter++;
                        }
                    }
                }
            }
            System.out.println(barnName + " ağılına " + counter + " adet hayvan yüklendi.");
        }
    }

    public static void readAllBarnFiles() throws IOException {
        if (!existingBarnNames.isEmpty()) {
            return;
        }

        InputStream counterStream = null;
        File counterFile = new File("src/main/resources/data/farm/CounterData.txt");
        if (counterFile.exists()) {
            counterStream = new FileInputStream(counterFile);
        } else {
            counterStream = DataService.class.getResourceAsStream("/data/farm/CounterData.txt");
        }

        if (counterStream != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(counterStream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] parts = line.split("=");
                    if (parts.length == 2) {
                        String species = parts[0].trim();
                        int count = Integer.parseInt(parts[1].trim());
                        if (species.equalsIgnoreCase("Cow")) {
                            Animal.setCowCounter(count);
                        } else if (species.equalsIgnoreCase("Sheep")) {
                            Animal.setSheepCounter(count);
                        } else if (species.equalsIgnoreCase("Goat")) {
                            Animal.setGoatCounter(count);
                        }
                    }
                }
            }
        }

        File folder = new File("src/main/resources/data/farm/barns");
        File[] files = folder.exists() ? folder.listFiles((dir, name) -> name.endsWith(".txt")) : null;

        if (files != null && files.length > 0) {
            for (File file : files) {
                String fileName = file.getName();
                String barnName = fileName.substring(0, fileName.lastIndexOf('.'));
                try {
                    readFromCSV(barnName);
                } catch (IOException e) {
                    System.err.println("Dosya okunurken hata oluştu: " + file.getName());
                }
            }
        } else {
            for (String barnName : DEFAULT_BARNS) {
                try {
                    readFromCSV(barnName);
                } catch (IOException e) {
                    System.err.println("Kaynak dosya okunurken hata oluştu: " + barnName);
                }
            }
        }
    }

    public static void writeToCSV(Animal animal) throws IOException {
        String path = "animals/data/" + animal.getBarnLocation();
        File directory = new File(path);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        File file = new File(directory, animal.getBarnLocation() + ".txt");
        boolean isNewFile = !file.exists();

        try (BufferedWriter bWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8))) {
            if (isNewFile) {
                bWriter.write(String.valueOf(animal.getBarnLocation().getCapacity()));
                bWriter.newLine();
            }

            String animalInformation = animal.getEarringNumber() + "," + animal.getGenus() + "," +
                    animal.getGender() + "," + animal.getHealthStatus() + "," +
                    animal.getWeight() + "," + animal.getBarnLocation();
            bWriter.write(animalInformation);
            bWriter.newLine();
        }
    }
}
