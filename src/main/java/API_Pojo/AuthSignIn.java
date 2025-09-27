package API_Pojo;

public class AuthSignIn {

    private String clientName;
    private String clientEmail;

    public AuthSignIn(){

    }

    public AuthSignIn(String clientName, String clientEmail){
        this.clientName = clientName;
        this.clientEmail = clientEmail;
    }

    public String getClientName(){
        return clientName;
    }
    public String setClientName(String clientName){
        return this.clientName = clientName;
    }

    public String getClientEmail(){
        return clientEmail;
    }

    public String setClientEmail(String clientEmail){
        return this.clientEmail=clientEmail;
    }
}
