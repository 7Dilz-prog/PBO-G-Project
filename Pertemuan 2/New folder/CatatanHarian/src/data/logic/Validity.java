package data.logic;

import data.Catatan;

public class Validity {
  public boolean checkIdentity(Catatan catatan, String inputUserId, String inputPassword) {
        
        // Cek apakah input userId sama dengan userId di objek catatan
        boolean isUserIdValid = catatan.getUserId().equals(inputUserId);
        
        // Cek apakah input password sama dengan password di objek catatan
        boolean isPasswordValid = catatan.getPassword().equals(inputPassword);

        return isUserIdValid && isPasswordValid;
    }
}

