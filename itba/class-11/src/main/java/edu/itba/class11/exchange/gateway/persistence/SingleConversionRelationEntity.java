package edu.itba.class11.exchange.gateway.persistence;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Entity
@Data
@Table(name = "single_conversion")
public class SingleConversionRelationEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column
	private Date date;

	@Column
	private String currencyFrom;

	@Column
	private String currencyTo;

	@Column
	private BigDecimal moneyFrom;

	@Column
	private BigDecimal moneyTo;
}
