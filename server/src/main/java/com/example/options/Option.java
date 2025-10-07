package com.example.options;

public class Option {
  private final OptionType optionType;
  private final double spotPrice;
  private final double strikePrice;
  private final double riskFreeRate;
  private final double volatility;
  private final double timeToExpiryYears;

  public Option(OptionType optionType,
                double spotPrice,
                double strikePrice,
                double riskFreeRate,
                double volatility,
                double timeToExpiryYears) {
    this.optionType = optionType;
    this.spotPrice = spotPrice;
    this.strikePrice = strikePrice;
    this.riskFreeRate = riskFreeRate;
    this.volatility = volatility;
    this.timeToExpiryYears = timeToExpiryYears;
  }

  public OptionType getOptionType() { return optionType; }
  public double getSpotPrice() { return spotPrice; }
  public double getStrikePrice() { return strikePrice; }
  public double getRiskFreeRate() { return riskFreeRate; }
  public double getVolatility() { return volatility; }
  public double getTimeToExpiryYears() { return timeToExpiryYears; }
}
