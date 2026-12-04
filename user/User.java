
package user;

public class User {

    private int user_id;
    private String user_name;
    private String username;
    private String password_hash;
    private String phone_number;
    private String CNIC;

    public User(int user_id, String user_name, String phone_number, String CNIC) {
        this.user_id = user_id;
        this.user_name = user_name;
        this.phone_number = phone_number;
        this.CNIC = CNIC;
    }

    public User(String user_name, String username, String password_hash,
                String phone_number, String CNIC) {
        this.user_name = user_name;
        this.username = username;
        this.password_hash = password_hash;
        this.phone_number = phone_number;
        this.CNIC = CNIC;
    }

    public int getUserId() {
        return user_id;
    }

    public void setUserId(int user_id) {
        this.user_id = user_id;
    }

    public String getUserName() {
        return user_name;
    }

    public void setUserName(String user_name) {
        this.user_name = user_name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return password_hash;
    }

    public void setPasswordHash(String password_hash) {
        this.password_hash = password_hash;
    }

    public String getPhoneNumber() {
        return phone_number;
    }

    public void setPhoneNumber(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getCNIC() {
        return CNIC;
    }

    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }
}
