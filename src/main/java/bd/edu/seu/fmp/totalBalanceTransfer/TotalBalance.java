package bd.edu.seu.fmp.totalBalanceTransfer;

import org.springframework.stereotype.Service;

@Service
public class TotalBalance {
    private double accountBalance;

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }
}
