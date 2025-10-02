package com.example.linrary.Entities;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.aspectj.bridge.IMessage;

@Entity
@Data

public class bookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


    @NotNull
    @Size(max=100, message = "Title can't exceed 100 characters")
    private String title;

    @NotNull(message = "Author is required")
    @Size(max=50, message = "Cant exceed 50 characters")
    private String author;

    @NotNull(message = "ISBN is required")
    @Pattern(regexp = "\\d{13}", message = "ISBN must be exactly 13 characters")
    @Column(unique = true)
    private String isbn;

    @NotNull(message = "Publication year is required")
    @Min(value=1900, message = "Publication year must be above 1900")
    private Integer year;
    private Boolean available;



}
