# Commodities-API Java Client

Official Java client for the [Commodities-API](https://commodities-api.com).

## Installation (via JitPack)

1. **Add the JitPack repository**:

```groovy
// build.gradle
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}
```

2. **Add dependency**:

```groovy
dependencies {
    implementation 'com.github.Zyla-Labs:commodities-java-sdk:v0.1.1'
}
```

El artefacto se publica en JitPack: https://jitpack.io/#Zyla-Labs/commodities-java-sdk/v0.1.1

## Usage

```java
import com.commodities.api.CommoditiesClient;

public class Example {
    public static void main(String[] args) {
        CommoditiesClient client = new CommoditiesClient("YOUR_ACCESS_KEY");

        var latest = client.getLatest("USD", "RICE,WHEAT,SUGAR");
        System.out.println(latest);

        var historical = client.getHistorical("2024-05-15", "USD", "WTIOIL,GOLD");
        System.out.println(historical);
    }
}
```

## Methods

- `getLatest(base, symbols)`
- `getHistorical(date, base, symbols)`
- `getTimeSeries(startDate, endDate, base, symbols)`
- `getFluctuation(startDate, endDate, base, symbols)`
- `convert(from, to, amount, date)`
- `getSymbols()`
- `getSeasonality(symbol, groupBy, years)` *(cuando el endpoint exista)*

## Error handling

```java
import com.commodities.api.CommoditiesClient;
import com.commodities.api.CommoditiesApiException;

public class ExampleErrorHandling {
    public static void main(String[] args) {
        try {
            var client = new CommoditiesClient("YOUR_ACCESS_KEY");
            var latest = client.getLatest("USD", "WTIOIL,GOLD");
            System.out.println(latest);
        } catch (CommoditiesApiException e) {
            System.err.println(e.getMessage());
            System.err.println("Status: " + e.getStatusCode());
            System.err.println("Code: " + e.getErrorCode());
        }
    }
}
```

## Publicación rápida con JitPack

1. Crear el repo (ejemplo):

   - `https://github.com/Zyla-Labs/commodities-api-java-client`

2. Subir `pom.xml`, `src/...`, `README.md`, `LICENSE`.

3. Crear un tag `v0.1.0` (o `0.1.0`):

```bash
git tag v0.1.0
git push origin v0.1.0
```

4. Ir a `https://jitpack.io`, pegar la URL del repo y build.

5. En tu documentación, mostrar el snippet de Gradle/Maven con:

```text
com.github.Zyla-Labs:commodities-api-java-client:0.1.0
```

Si después querés el camino “full enterprise” (Maven Central como PyPI para Java),
se pueden seguir los pasos de Sonatype, firma GPG, etc.

