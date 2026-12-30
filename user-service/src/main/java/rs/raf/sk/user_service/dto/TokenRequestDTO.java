package rs.raf.sk.user_service.dto;

public class TokenRequestDTO {
    private String userName;
    private String password;

    public TokenRequestDTO(){};
    public TokenRequestDTO(String userName, String password){
        this.userName = userName;
        this.password = password;
    };

    public String getUserName(){return userName;}
    public String getPassword(){return password;}

    public void setUserName(String userName){this.userName = userName;}
    public void setPassword(String password){this.password = password;}
}
