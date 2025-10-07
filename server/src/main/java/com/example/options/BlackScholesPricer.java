package com.example.options;

public final class BlackScholesPricer {
  private BlackScholesPricer() {}

  public static double price(Option option) {
    double s = option.getSpotPrice();
    double k = option.getStrikePrice();
    double r = option.getRiskFreeRate();
    double sigma = option.getVolatility();
    double t = Math.max(0.0, option.getTimeToExpiryYears());

    if (t == 0.0 || sigma == 0.0) {
      double intrinsic = option.getOptionType() == OptionType.CALL ? Math.max(0.0, s - k) : Math.max(0.0, k - s);
      return intrinsic; // At expiry or zero vol: intrinsic value
    }

    double sqrtT = Math.sqrt(t);
    double d1 = (Math.log(s / k) + (r + 0.5 * sigma * sigma) * t) / (sigma * sqrtT);
    double d2 = d1 - sigma * sqrtT;

    if (option.getOptionType() == OptionType.CALL) {
      return s * NormalDistribution.cdf(d1) - k * Math.exp(-r * t) * NormalDistribution.cdf(d2);
    } else {
      return k * Math.exp(-r * t) * NormalDistribution.cdf(-d2) - s * NormalDistribution.cdf(-d1);
    }
  }
}
