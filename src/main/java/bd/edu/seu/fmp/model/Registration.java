package bd.edu.seu.fmp.model;

import bd.edu.seu.fmp.Utility.AccountType;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private String name;
    private String number;
    private String password;
    private AccountType accountType;


    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    private List<String> roleList=new ArrayList<>();
    public Registration() {
    }

    public Registration(String name, String number, String password) {
        this.name = name;
        this.number = number;
        this.password = password;
    }

    public Registration(int id, String name, String number, String password, AccountType accountType, List<String> roleList) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.password = password;
        this.accountType = accountType;
        this.roleList = roleList;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public List<String> getRoleList() {
        return roleList;
    }

    public void setRoleList(List<String> roleList) {
        this.roleList = roleList;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = new BCryptPasswordEncoder().encode(password);
    }
}
