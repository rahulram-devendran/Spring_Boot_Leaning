package com.Spring.webApp1.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String publisherName;

    @Builder.Default
    @OneToMany(mappedBy = "publisher")
    private Set<Book> bookSet = new HashSet<>();

}
