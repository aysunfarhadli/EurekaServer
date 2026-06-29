package com.ltc.serviceaclient.repository;

import com.ltc.serviceaclient.model.EstateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstateRepository extends JpaRepository<EstateEntity, Long> {
}
