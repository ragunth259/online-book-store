package com.iliamalafeev.bookstore.bookstore_backend.repository;

import com.iliamalafeev.bookstore.bookstore_backend.model.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepository extends JpaRepository<TestEntity, Long> {
}
