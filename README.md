# BFHL API

A Spring Boot REST API for the BFHL challenge.

## Endpoint

- Method: `POST`
- Route: `/bfhl`
- Content-Type: `application/json`

## Request

```
{
  "data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
}
```

## Response

```
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["5"],
  "even_numbers": ["2", "4", "92"],
  "alphabets": ["A", "Y", "B"],
  "special_characters": ["&", "-", "*"],
  "sum": "103",
  "concat_string": "ByA"
}
```

## Run locally

```
cd "c:\Users\ak\Desktop\java api round"
mvn spring-boot:run
```

Then send requests to `http://localhost:8080/bfhl`.
