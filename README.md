# Currency Exchange Service

An application for the "Currency Exchange" practical case of the
[Skillbox](https://skillbox.ru) learning platform.

The service stores currencies and their exchange rates to the Russian ruble,
converts amounts to rubles and updates the rates from the Central Bank of Russia
every hour.

## Technologies

- Java 17
- Spring Boot 2.7
- Maven 3
- Lombok
- MapStruct
- Liquibase
- PostgreSQL
- JAXB (parsing the Central Bank XML)
- Checkstyle (Google Java Style)

## Requirements

### JDK 17

The project uses Java 17 syntax. JDK 17 or newer is required to run it locally.

### Docker

Docker is used to run the PostgreSQL database.

### Internet connection

The service downloads the current exchange rates from the Central Bank of Russia.

## Configuration

The settings are in [application.yml](src/main/resources/application.yml).
The values below can be overridden with environment variables:

| Variable | Description | Default |
|----------|-------------|---------|
| `DB_URL` | Database URL | `jdbc:postgresql://localhost:5432/postgres` |
| `DB_USER` | Database user | `postgres` |
| `DB_PASSWORD` | Database password | `postgres` |
| `CBR_URL` | Central Bank daily rates XML | `https://cbr.ru/scripts/XML_daily.asp` |

If `cbr.ru` is not available, use the mirror
`CBR_URL=https://www.cbr-xml-daily.ru/daily_utf8.xml`.

The update interval is set by `currency.cbr.update-rate-ms` (default 3 600 000 ms,
one hour). The first update runs right after the start.

## Running locally

### Start the database container

```bash
docker run -p 5432:5432 --name postgres -e POSTGRES_PASSWORD=postgres -d postgres
```

The database user is `postgres`. If port 5432 is busy, publish the container on
another port, for example `-p 5434:5432`, and set
`DB_URL=jdbc:postgresql://localhost:5434/postgres`.

The database schema is created by Liquibase migrations on the first start. The data
is kept between restarts.

### IntelliJ IDEA

Run the `main` method of the `Application` class.

## Currency rates update

Every hour the service downloads the daily rates XML from the Central Bank and
saves it to the database:

- a currency with a known ISO char code (for example, `USD`) is updated;
- a currency that is not in the database yet is created;
- legacy records without a char code are matched once by the numeric ISO code,
  so no duplicates are created.

The result of each update is written to the log, for example
`Currencies saved: 54 updated, 0 added`.

## API

### Get all currencies

```bash
curl --request GET \
  --url http://localhost:8080/api/currency/
```

```json
{
  "currencies": [
    {"name": "Австралийский доллар", "value": 53.8711},
    {"name": "Доллар США", "value": 83.2114}
  ]
}
```

### Get a currency by id

```bash
curl --request GET \
  --url http://localhost:8080/api/currency/1333
```

```json
{
  "id": 1333,
  "name": "Доллар США",
  "nominal": 1,
  "value": 83.2114,
  "isoNumCode": 840,
  "isoCharCode": "USD"
}
```

### Convert an amount to rubles by the numeric currency code

```bash
curl --request GET \
  --url 'http://localhost:8080/api/currency/convert?value=100&numCode=840'
```

The rate is published for the currency nominal (for example, for 100 yen), so the
amount is multiplied by the rate and divided by the nominal.

### Create a currency

```bash
curl --request POST \
  --url http://localhost:8080/api/currency/create \
  --header 'Content-Type: application/json' \
  --data '{
  "name": "Gotham City Dollar",
  "nominal": 3,
  "value": 32.2,
  "isoNumCode": 1337,
  "isoCharCode": "GCD"
}'
```

## Code style check

The build checks the code with Checkstyle (Google Java Style) and fails on
violations:

```bash
./mvnw clean verify
```