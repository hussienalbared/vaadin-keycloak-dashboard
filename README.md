# Vaadin Keycloak Dashboard

A Vaadin 25 dashboard starter secured with Keycloak through Spring Security OpenID Connect.

## Requirements

- Java 21 or newer
- Maven 3.9+
- A running Keycloak 25+ server

## Configure Keycloak

In the Keycloak administration console:

1. Create a realm named `vaadin`.
2. Create an OpenID Connect client named `vaadin-app`.
3. Enable **Client authentication** and **Standard flow**.
4. Add `http://localhost:8081/login/oauth2/code/keycloak` as a valid redirect URI.
5. Add `http://localhost:8081/*` as a valid post-logout redirect URI and `http://localhost:8081` as a web origin.
6. Copy the client secret from the client credentials tab and create a user in the realm.

The default issuer URL is `http://localhost:8080/realms/vaadin`. Override it and the client credentials with environment variables when needed:

```bash
export KEYCLOAK_ISSUER_URI=http://localhost:8080/realms/vaadin
export KEYCLOAK_CLIENT_ID=vaadin-app
export KEYCLOAK_CLIENT_SECRET='<client-secret-from-keycloak>'
mvn spring-boot:run
```

Open [http://localhost:8081](http://localhost:8081). Unauthenticated users are redirected to Keycloak. The dashboard displays the authenticated principal and includes a sign-out action that ends the local session and invokes the OpenID Connect logout flow.

Never commit a real client secret. Configure `KEYCLOAK_CLIENT_SECRET` through your deployment environment or secret manager.

## Build

```bash
mvn -DskipTests package
```
