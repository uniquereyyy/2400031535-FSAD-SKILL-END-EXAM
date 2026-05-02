package com.klef.fsad.exam;


import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="customer_account")
public class CustomerAccount 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String name;
    String description;

    @Temporal(TemporalType.DATE)
    Date date;

    String status;

    // Constructor
    public CustomerAccount(String name, String description, Date date, String status) 
    {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
    }

    // Default constructor (required)
    public CustomerAccount() {}
}
