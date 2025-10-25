package com.skillhive.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private BigDecimal budget;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public BigDecimal getBudget(){return budget;}
    public void setBudget(BigDecimal budget){this.budget=budget;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public Category getCategory(){return category;}
    public void setCategory(Category category){this.category=category;}
}
