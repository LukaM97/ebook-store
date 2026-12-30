package rs.raf.sk.user_service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Language {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String shortName;

    public  Long getId() {return id;}
    public String getName() {return name;}
    public String getShortName() {return shortName;}

    public void setId(Long id){this.id = id;}
    public void setName(String name){this.name = name;}
    public void setShortName(String shortName){this.shortName = shortName;}
}
