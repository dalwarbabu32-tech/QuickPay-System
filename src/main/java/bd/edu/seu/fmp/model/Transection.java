package bd.edu.seu.fmp.model;

import bd.edu.seu.fmp.Utility.TransectionType;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
public class Transection {
   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private String number;
    private double amount;
    private Date date;
    private TransectionType tType;
    private String userNumberTransection;
    private String  agentNumberTransection;



    public Transection(String number, double amount, Date date, TransectionType tType) {
        this.number = number;
        this.amount = amount;
        this.date = date;
        this.tType = tType;
    }

    public Transection(String number, double amount, Date date, TransectionType tType, String userNumberTransection, String agentNumberTransection) {
        this.number = number;
        this.amount = amount;
        this.date = date;
        this.tType = tType;
        this.userNumberTransection = userNumberTransection;
        this.agentNumberTransection = agentNumberTransection;
    }

    public Transection(String number, double amount) {
        this.number = number;
        this.amount = amount;
    }

    public Transection() {

    }


    public String getUserNumberTransection() {
        return userNumberTransection;
    }

    public void setUserNumberTransection(String userNumberTransection) {
        this.userNumberTransection = userNumberTransection;
    }

    public String getAgentNumberTransection() {
        return agentNumberTransection;
    }

    public void setAgentNumberTransection(String agentNumberTransection) {
        this.agentNumberTransection = agentNumberTransection;
    }

    public double getAmount() {
        return amount;
    }


    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }


    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public TransectionType gettType() {
        return tType;
    }

    public void settType(TransectionType tType) {
        this.tType = tType;
    }
}
