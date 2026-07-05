package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Wishlistitem;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlistitem, Long> {

    List<Wishlistitem> findByAccountId(Long accountId);

}