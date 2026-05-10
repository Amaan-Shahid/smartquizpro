package utils;

import java.io.*;

public class FileHandler {

    public static void saveObject(Object obj, String path) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(path));

            out.writeObject(obj);
            out.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Object loadObject(String path) {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(path));

            Object obj = in.readObject();

            in.close();

            return obj;

        } catch (Exception e) {
            return null;
        }
    }
}