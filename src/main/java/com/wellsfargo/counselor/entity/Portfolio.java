//portfolio
package com.wellsfargo.counselor.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue()
    private long portfolioId;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    
    @Column(nullable = false)
    private LocalDateTime creationDate;

    protected Portfolio() {}

    public Portfolio(Client client, LocalDateTime creationDate) {
        this.client = client;
        this.creationDate=creationDate;
    }
    
     public Long getPortfolioId() {
        return portfolioId;
    }

    
    public Client getClient() { 
        return client;
    }
    
    public void setClient(Client client) {
    this.client = client;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreatedAt(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }
    

}
