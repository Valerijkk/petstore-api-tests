package io.petstore.config;

public final class Config {
    private Config() {}

    public static String baseUrl() {
        String sys = System.getProperty("petstore.baseUrl");
        if (sys != null && !sys.isBlank()) return sys.trim();

        String env = System.getenv("PETSTORE_BASE_URL");
        if (env != null && !env.isBlank()) return env.trim();

        // Swagger Petstore "V2" base
        return "https://petstore.swagger.io/v2";
    }

    public static boolean httpDebug() {
        String sys = System.getProperty("petstore.httpDebug");
        if (sys != null) return Boolean.parseBoolean(sys);

        String env = System.getenv("PETSTORE_HTTP_DEBUG");
        if (env != null) return Boolean.parseBoolean(env);

        return false;
    }
}
