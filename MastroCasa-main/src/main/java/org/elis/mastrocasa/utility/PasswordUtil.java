package org.elis.mastrocasa.utility;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String password) {

        int workload = 12; // costo computazionale

        String salt = BCrypt.gensalt(workload);

        return BCrypt.hashpw(password, salt);
    }
    
    public static boolean checkPassword(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }

}
