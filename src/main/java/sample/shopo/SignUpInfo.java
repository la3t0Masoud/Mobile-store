package sample.shopo;

public class SignUpInfo {
    private String UserName;
    private String EmailAddress;
    private String PhoneNumber;
    private String Address;
    private String Password;
    private String PasswordAgain;

    public String getUserName() {
        return UserName;
    }
    public void setUserName(String userName) {
        this.UserName = userName;
    }

    public String getEmailAddress() {
        return EmailAddress;
    }
    public void setEmailAddress(String emailAddress) {
        EmailAddress = emailAddress;
    }

    public String getPhoneNumber() { return PhoneNumber; }
    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getAddress() {
        return Address;
    }
    public void setAddress(String address) {
        Address = address;
    }

    public String getPassword() {
        return Password;
    }
    public void setPassword(String password) {
        Password = password;
    }

    public String getPasswordAgain() {
        return PasswordAgain;
    }
    public void setPasswordAgain(String passwordAgain) {
        PasswordAgain = passwordAgain;
    }


}