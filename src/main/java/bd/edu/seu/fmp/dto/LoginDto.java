package bd.edu.seu.fmp.dto;

public class LoginDto {
    private String number;
    private String password;
    private boolean succesDto;

    public LoginDto() {
    }

    public LoginDto(String number, String password) {
        this.number = number;
        this.password = password;
    }

    public boolean isSuccesDto() {
        return succesDto;
    }

    public void setSuccesDto(boolean succesDto) {
        this.succesDto = succesDto;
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
        this.password = password;
    }
}
