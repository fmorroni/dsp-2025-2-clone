package edu.itba.class11.exchange.gateway.persistence.mapper;

import edu.itba.class11.exchange.domain.persistence.SingleConversionEntity;
import edu.itba.class11.exchange.gateway.persistence.SingleConversionRelationEntity;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Component
public class ConversionMapper {

	public SingleConversionRelationEntity toRelationalEntity(SingleConversionEntity entity) {
		final var relationEntity = new SingleConversionRelationEntity();
		relationEntity.setDate(Date.valueOf(entity.date()));
		relationEntity.setCurrencyFrom(entity.from().currency().name());
		relationEntity.setCurrencyTo(entity.to().currency().name());
		relationEntity.setMoneyTo(entity.to().amount());
		relationEntity.setMoneyFrom(entity.from().amount());
		return relationEntity;
	}
}
