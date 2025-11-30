package com.reins.bookstore.repository;

import com.reins.bookstore.entity.Tag;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import java.util.Set;


public interface TagRepository extends Neo4jRepository<Tag, Long> {

    // 核心：Cypher 查询
    // 匹配与目标标签距离为 0到2 的所有节点
    // 0..2 意味着包含：它自己、直接邻居、邻居的邻居
    @Query("MATCH (start:Tag {name: $tagName})-[*0..1]-(related:Tag) " +
           "RETURN DISTINCT related.name")
    Set<String> findRelatedTagsInOneHops(String tagName);
}