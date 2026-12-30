package rs.raf.sk.user_service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String password;
    private Date dateOfBirth;
    private String chosenLanguage;
    private int numOfDownloadedBooks;
    private Role role;
    private Status status = Status.OK;

    public Long getId(){return id;}
    public String getFirstName(){return firstName;}
    public String getLastName(){return lastName;}
    public String getUserName(){return userName;}
    public String getEmail(){return email;}
    public String getPassword(){return password;}
    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    public String getChosenLanguage(){return chosenLanguage;}
    public int getNumOfDownloadedBooks(){return numOfDownloadedBooks;}
    public Role getRole(){return role;}
    public Status getStatus(){return status;}

    public void setId(Long id){this.id = id;}
    public void setFirstName(String firstName){this.firstName = firstName;}
    public void setLastName(String lastName){this.lastName = lastName;}
    public void setUserName(String userName){this.userName = userName;}
    public void setEmail(String email){this.email = email;}
    public void setPassword(String password){this.password = password;}
    public void setDateOfBirth(Date date){this.dateOfBirth = date;}
    public void setChosenLanguage(String language){this.chosenLanguage = language;}
    public void setNumOfDOwnloadedBooks(int num){this.numOfDownloadedBooks = num;}
    public void setRole(Role role){this.role = role;}
    public void setStatus(Status status){this.status = status;}
}
