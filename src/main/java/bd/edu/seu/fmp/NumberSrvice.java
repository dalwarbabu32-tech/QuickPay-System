package bd.edu.seu.fmp;

import org.springframework.stereotype.Service;

@Service
public class NumberSrvice {

    private String Loginnumber;  // নম্বর স্টোর করার জন্য একটি ফিল্ড

    public String getLoginnumber() {
        return Loginnumber;
    }

    public void setLoginnumber(String loginnumber) {
        Loginnumber = loginnumber;
    }
}
