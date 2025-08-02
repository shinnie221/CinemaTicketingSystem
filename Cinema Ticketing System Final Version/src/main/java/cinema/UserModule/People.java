package cinema.UserModule;

public class People {
    private String name;
    private String password;

    // Getter Methods
    public String getName(){
        return name;
    }

    public String getPassword(){
        return password;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPassword(String password){
        this.password = password;
    }

    // Constructor
    public People(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public void createStaff(String usernameInput, String password){
        this.setName(usernameInput);
        this.setPassword(password);
    }
}