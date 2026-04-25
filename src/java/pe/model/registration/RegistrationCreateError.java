package pe.model.registration;

import java.io.Serializable;

public class RegistrationCreateError implements Serializable {

    private String usernameLengthError;
    private String passwordLengthError;
    private String lastnameLengthError;
    private String confirmLengthErr;
    private String usernameIsExisted;

    public RegistrationCreateError() {
    }

    public String getUsernameLengthError() {
        return usernameLengthError;
    }

    public void setUsernameLengthError(String usernameLengthError) {
        this.usernameLengthError = usernameLengthError;
    }

    public String getPasswordLengthError() {
        return passwordLengthError;
    }

    public void setPasswordLengthError(String passwordLengthError) {
        this.passwordLengthError = passwordLengthError;
    }

    public String getLastnameLengthError() {
        return lastnameLengthError;
    }

    public void setLastnameLengthError(String lastnameLengthError) {
        this.lastnameLengthError = lastnameLengthError;
    }

    public String getConfirmLengthErr() {
        return confirmLengthErr;
    }

    public void setConfirmLengthErr(String confirmLengthErr) {
        this.confirmLengthErr = confirmLengthErr;
    }

    public String getUsernameIsExisted() {
        return usernameIsExisted;
    }

    public void setUsernameIsExisted(String usernameIsExisted) {
        this.usernameIsExisted = usernameIsExisted;
    }
}
