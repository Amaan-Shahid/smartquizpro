package service;

import model.Admin;
import utils.FileHandler;

import java.io.File;

public class AuthManager {

    private static final String PATH = "src/data/admin.dat";

    public static boolean adminExists() {
        return new File(PATH).exists();
    }

    public static void registerAdmin(Admin admin) {
        FileHandler.saveObject(admin, PATH);
    }

    public static boolean login(String user,
                                String pass) {

        Admin admin =
                (Admin) FileHandler.loadObject(PATH);

        if(admin == null)
            return false;

        return admin.login(user, pass);
    }
}