package com.alfathafp.sdet.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Centralised test config — single source of truth for env-driven values. Defaults live in
 * config.properties; env vars override them. Test data (users, products, checkout info) lives in
 * data/, not here.
 */
public final class Config {

  private static final Properties PROPS = load();

  private Config() {}

  private static Properties load() {
    Properties props = new Properties();
    try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (in != null) {
        props.load(in);
      }
    } catch (IOException e) {
      throw new IllegalStateException("Cannot load config.properties", e);
    }
    return props;
  }

  private static String value(String key, String env) {
    String fromEnv = System.getenv(env);
    if (fromEnv != null && !fromEnv.isBlank()) {
      return fromEnv;
    }
    return PROPS.getProperty(key);
  }

  public static String baseUrl() {
    return value("baseUrl", "BASE_URL");
  }

  public static String apiBaseUrl() {
    return value("apiBaseUrl", "API_BASE_URL");
  }

  public static String browser() {
    return value("browser", "BROWSER");
  }

  public static boolean headless() {
    return Boolean.parseBoolean(value("headless", "HEADLESS"));
  }

  public static int timeoutShort() {
    return Integer.parseInt(PROPS.getProperty("timeout.short"));
  }

  public static int timeoutMedium() {
    return Integer.parseInt(PROPS.getProperty("timeout.medium"));
  }

  public static int timeoutLong() {
    return Integer.parseInt(PROPS.getProperty("timeout.long"));
  }
}
