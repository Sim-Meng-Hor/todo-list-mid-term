package model;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class Product {
    private int id;
    private String title;
    private Status status;
    private String description;
    private Priority priority;
    private LocalDate dueDate;
    private LocalDateTime createDate;
    private Boolean isCompleted = false;
    private String category;
    private Boolean deleted = false;
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public Boolean getIsCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public Product(){}

    public Product(String title, Status status, String description, Priority priority, LocalDate dueDate, LocalDateTime createDate, Boolean isCompleted, String category, Boolean deleted) {
        this.title = title;
        this.status = status;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createDate = createDate;
        this.isCompleted = isCompleted;
        this.category = category;
        this.deleted = deleted;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", status=" + status +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                ", dueDate=" + dueDate +
                ", createDate=" + createDate +
                ", isCompleted=" + isCompleted +
                ", category='" + category + '\'' +
                ", deleted=" + deleted +
                '}';
    }
}
