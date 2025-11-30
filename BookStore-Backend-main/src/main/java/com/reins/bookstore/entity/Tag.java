package com.reins.bookstore.entity;

import org.springframework.data.neo4j.core.schema.Node;

import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.neo4j.core.schema.Id;


import org.springframework.data.neo4j.core.schema.GeneratedValue;

@Node("Tag")
@Data
@NoArgsConstructor
public class Tag {
    @Id
    @GeneratedValue
    private Long id;

    private String name; // 例如 "Fiction", "Sci-Fi"


    // SUB_CATEGORY 关系：指向子分类
    //@Relationship(type = "SUB_CATEGORY", direction = Relationship.Direction.OUTGOING)
    //private Set<Tag> subTags;

    // RELATED_TO 关系：指向相关标签
    //@Relationship(type = "RELATED_TO", direction = Relationship.Direction.OUTGOING)
    //private Set<Tag> relatedTags;
}