# Online Shopping (Spring Boot)

Spring Boot project with:
- OAuth 2.0 authorization server + resource server
- GraphQL endpoint (`/graphql`) and GraphiQL UI (`/graphiql`)
- REST endpoints (`/api/**`)

## Stack
- Java 17
- Spring Boot 3.3.5
- Spring Security OAuth2 Authorization Server
- Spring GraphQL

## Run
```bash
mvn spring-boot:run
```

## Demo credentials
- User: `shopper` / `password`
- User: `admin` / `password`
- OAuth client: `shopping-client` / `secret`

## OAuth2 token flow (Authorization Code)
1. Open authorize URL in browser:
```text
http://localhost:8080/oauth2/authorize?response_type=code&client_id=shopping-client&scope=shopping.read%20shopping.write&redirect_uri=http://127.0.0.1:8080/login/oauth2/code/shopping-client
```
2. Login and approve consent.
3. Copy `code` from redirect URL.
4. Exchange code for token:
```bash
curl -u shopping-client:secret \
  -X POST http://localhost:8080/oauth2/token \
  -d "grant_type=authorization_code" \
  -d "code=<AUTH_CODE>" \
  -d "redirect_uri=http://127.0.0.1:8080/login/oauth2/code/shopping-client"
```

## Sample REST APIs
```bash
curl -H "Authorization: Bearer <TOKEN>" http://localhost:8080/api/products

curl -X POST http://localhost:8080/api/cart/items \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"productId":1001,"quantity":2}'
```

## Sample GraphQL query
```bash
curl -X POST http://localhost:8080/graphql \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"query":"query { products { id name price stock } }"}'
```
