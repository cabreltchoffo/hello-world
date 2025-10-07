package com.example.options;

final class NormalDistribution {
  private static final double INV_SQRT_2PI = 0.39894228040143267793994605993438; // 1 / sqrt(2*pi)

  private NormalDistribution() {}

  static double pdf(double x) {
    return INV_SQRT_2PI * Math.exp(-0.5 * x * x);
  }

  // Abramowitz and Stegun approximation for CDF
  static double cdf(double x) {
    double absX = Math.abs(x);
    double k = 1.0 / (1.0 + 0.2316419 * absX);
    double a1 = 0.319381530;
    double a2 = -0.356563782;
    double a3 = 1.781477937;
    double a4 = -1.821255978;
    double a5 = 1.330274429;
    double poly = (((((a5 * k) + a4) * k) + a3) * k + a2) * k + a1;
    double c = 1.0 - pdf(absX) * poly * k;
    return x >= 0 ? c : 1.0 - c;
  }
}
