package edu.itba.class11.exchange.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import edu.itba.class11.exchange.api.mapper.ExchangeMapper;
import edu.itba.class11.exchange.domain.usecases.CurrencyConverterUseCase;
import edu.itba.class11.exchange.dto.MoneyAmount;
import edu.itba.class11.exchange.dto.PersistedConversion;
import edu.itba.class11.exchange.dto.SingleConversionRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ExchangeController implements edu.itba.class11.api.ConvertApi {

  private final CurrencyConverterUseCase currencyConverterUseCase;

  private final ExchangeMapper exchangeMapper = new ExchangeMapper();

  @Override
  public ResponseEntity<MoneyAmount> convertPost(final SingleConversionRequest singleConversionRequest) {
    final var moneyAmount = this.exchangeMapper.toDomainMoneyAmount(singleConversionRequest.getSourceAmount());
    final var currency = this.exchangeMapper.toDomainCurrency(singleConversionRequest.getTargetCurrency());

    final var result = this.currencyConverterUseCase.convert(moneyAmount, currency);

    return ResponseEntity.ok(new MoneyAmount(result.currency().toString(), result.amount()));
  }

  @Override
  public ResponseEntity<List<PersistedConversion>> convertGet() {
    final var history = this.currencyConverterUseCase.getHistory();
    final var dtoList = history.stream()
        .map(this.exchangeMapper::toPersistedConversion)
        .toList();

    return ResponseEntity.ok(dtoList);
  }
}
