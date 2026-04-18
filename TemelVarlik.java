package model;

import java.time.LocalDateTime;

// Abstract Sınıf 1
public abstract class TemelVarlik {
    private int id;
    private LocalDateTime createdDate;

    public TemelVarlik(int id) {
        this.id = id;
        this.createdDate = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    // Abstract metot 1
    public abstract String getDetails();

    // Abstract metot 2
    public abstract String getType();

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}