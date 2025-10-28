package edu.itba.class11.exchange.gateway.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaConversionRepository extends JpaRepository<SingleConversionRelationEntity, Long> {
}
