package com.yanase.snsagent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yanase.snsagent.entity.SnsPost;

public interface SnsPostRepository extends JpaRepository<SnsPost, Long> {

    List<SnsPost> findAllByOrderByCreatedAtDesc();
}