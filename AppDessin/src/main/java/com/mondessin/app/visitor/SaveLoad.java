package com.mondessin.app.visitor;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import com.mondessin.app.core.AForme;
import com.mondessin.app.core.GestionnaireFormes;

public class SaveLoad {
    public static void saveToFileBinary(GestionnaireFormes gestionnaire, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(gestionnaire.getFormes());
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
            e.printStackTrace();

        }
    }

    @SuppressWarnings("unchecked")
    public static void loadFromFileBinary(GestionnaireFormes gestionnaire, String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            gestionnaire.getFormes().clear();
            gestionnaire.getFormes().addAll((List<AForme>) ois.readObject());
            for(AForme formes : gestionnaire.getFormes()) {
                System.out.println(formes.getClass().getSimpleName());
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
        }
    }

}
