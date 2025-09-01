package lesson18;

public class User {
    private String login;
    private String password;

    public User(String login, String password) {
        if (login.length() > 7)
            this.login = login;
        if (password.length() > 7)
            this.password = password;
    }

    public String getLogin(){
        return login;
    }

    public void setLogin(String login) {
        if (login.length() > 7)
            this.login = login;
    }


//    public void turnOn(){
//
//    }


}
