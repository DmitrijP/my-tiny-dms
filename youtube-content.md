# Zertifikate

1. **SelfSigned Zertifikat für SSL / HTTPS im lokalen Zertifikatstore**
2. **SelfSigned Zertifikat für Keycloak mit mehreren Subject Alt Names für Keycloak und Android**
3. **Security Konfiguration für Spring Boot als ResourceServer** 

## Neues Zertifikat 

```bash
[ req ]  
default_bits       = 2048  
distinguished_name = req_distinguished_name  
x509_extensions    = req_ext
prompt             = no  
  
[ req_distinguished_name ]  
C = DE  
ST = Baden Wuerttemberg  
L = Mannehim  
O = My Cool App COrp  
OU = Team My Cool App  
CN = 10.0.2.2  
  
[ req_ext ]  
subjectAltName = @alt_names  
  
[ alt_names ]  
DNS.1 = localhost
IP.1 = 10.0.2.2
```

Wenn wir die Datei erstellt haben führen wir folgenden Befehl in dem selben Verzeichnis aus.
```bash
openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
  -keyout keycloak.key \
  -out keycloak.crt \
  -config keycloak.cnf \
  -extensions req_ext
```
Damit erstellen wir das Zertifikat und die Keyfile die von Keycloak für das Bereitstellen des `HTTPS`Endpunkts verwendet werden.


Danach erstellen wir direkt das Zertifikat für Android mit folgendem Befehl
```
openssl x509 -in keycloak.crt -out keycloak.der -outform DER
```
File in Android setzen

## TrustStore
Zertifikat von Keycloak herunterladen und importieren
```bash
keytool -importcert \
  -alias keycloak \
  -file keycloak.pem \
  -keystore truststore.p12 \
  -storetype PKCS12 \
  -storepass trustpass
```

Die Truststore einlesen
```java
@Configuration
public class TrustStoreConfig {

    @Value("${app.ssl.trust-store}")
    private String trustStore;

    @Value("${app.ssl.trust-store-password}")
    private String trustStorePassword;

    @PostConstruct
    public void init() {
        System.setProperty("javax.net.ssl.trustStore", trustStore);
        System.setProperty("javax.net.ssl.trustStorePassword", trustStorePassword);
    }

}
```

Config 
```properties

app.ssl.trust-store=/Users/dmitrij.patuk/code/IdeaProjects/ourdms/ourdms-web/src/main/resources/truststore/truststore.p12
app.ssl.trust-store-password=trustpass

```

## Dependencies für Authentifizierung
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-oauth2-resource-server</artifactId>
    </dependency>
</dependencies>
```

## Properties für Autoconfiguration
```properties
spring.security.oauth2.resourceserver.jwt.issuer-uri=https://localhost:8443/realms/my-enterprise-realm/
```

## JWK Validator
```java
@Configuration
public class JwtConfig {

    @Bean
    public JwtDecoder jwtDecoder() {
        var decoder = NimbusJwtDecoder
                .withJwkSetUri("https://localhost:8443/realms/my-enterprise-realm/protocol/openid-connect/certs")
                .build();

        decoder.setJwtValidator(tokenValidator());
        return decoder;
    }


    public OAuth2TokenValidator<Jwt> tokenValidator() {
        var issuerValidator = new JwtIssuerValidator(
                "https://10.0.2.2:8443/realms/my-enterprise-realm");
        final List<OAuth2TokenValidator<Jwt>> validators =
                List.of(new JwtTimestampValidator(),
                        issuerValidator);
        return new DelegatingOAuth2TokenValidator<>(validators);
    }
}
```

JWT Konfig
```java
@Configuration
public class JWTSecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer((oauth2) -> oauth2.jwt(
                        Customizer.withDefaults()));
        return http.build();
    }
}
```
