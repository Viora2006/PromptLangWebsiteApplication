package app;

public class Credentials {
    private boolean loginValid;
    private int user_id;

    public Credentials(){
        this.loginValid = false;
        this.user_id = -1;

    }

    public int getUser_id(){
        return user_id;
    }
    public void setuser_id(int user_id){
        this.user_id = user_id;
    }
    public void setLoginValidTrue(){
        this.loginValid = true;
    }
    public boolean getLoginValid(){
        return loginValid;
    }
    }

