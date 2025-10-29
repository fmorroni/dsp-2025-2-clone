package edu.itba.class11.exchange.gateway.persistence;

import edu.itba.class11.exchange.domain.persistence.ConversionGateway;
import edu.itba.class11.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.class11.exchange.gateway.persistence.mapper.ConversionMapper;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RelationalConversionGateway implements ConversionGateway {

  private final JpaConversionRepository jpaConversionRepository;

  private final ConversionMapper conversionMapper;

  @Override
  public void save(SingleConversionEntity entity) {
    this.jpaConversionRepository.save(this.conversionMapper.toRelationalEntity(entity));
  }

  @Override
  public List<SingleConversionEntity> getHistory() {
    return this.jpaConversionRepository.findAll()
        .stream()
        .map(this.conversionMapper::toDomainEntity)
        .toList();
  }
}
