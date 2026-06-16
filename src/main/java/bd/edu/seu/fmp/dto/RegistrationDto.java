package bd.edu.seu.fmp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;



public class RegistrationDto {

    private String name;
    private String number;
    private String password;
   private boolean successRegDto;

    public boolean isSuccessRegDto() {
        return successRegDto;
    }

    public void setSuccessRegDto(boolean successRegDto) {
        this.successRegDto = successRegDto;
    }

    public RegistrationDto() {
    }

    public RegistrationDto(String name, String number, String password) {
        this.name = name;
        this.number = number;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
