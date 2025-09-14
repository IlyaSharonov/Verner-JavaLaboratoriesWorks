package utils;

import services.FitnessService;
import java.io.*;

public class FileManager {
    public void saveToFile(FitnessService service, String filename) {
        // Просто вызываем метод saveToFile из FitnessService
        service.saveToFile(filename);
    }
}