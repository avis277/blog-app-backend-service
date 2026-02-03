package com.springboot.blog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    private String body;
    //means multiple comments belong to one post
    @ManyToOne(fetch = FetchType.LAZY)          //The FetchType.LAZY tells Hibernate to only fetch the related entities from database when you use the relationship
    @JoinColumn(name = "post_id",nullable = false)         //@JoinColumn annotation is used to specify foriegn key, so post table is joined with comments table with post_id of comments table
    private Post post;

}
