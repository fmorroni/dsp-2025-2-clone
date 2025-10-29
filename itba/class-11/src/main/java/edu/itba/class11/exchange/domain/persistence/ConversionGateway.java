package edu.itba.class11.exchange.domain.persistence;

import java.util.List;

public interface ConversionGateway {

  void save(SingleConversionEntity entity);

  List<SingleConversionEntity> getHistory();
}
