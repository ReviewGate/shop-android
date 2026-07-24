# Shelf — the storefront (Android)

The mobile storefront: a product catalogue and a cart. Kotlin + Jetpack Compose, MVVM
(ViewModel + StateFlow + Repository), coroutines, Retrofit.

## Development

```bash
./gradlew :app:assembleDebug
./gradlew :app:installDebug
```

## Layout

```
app/src/main/java/com/shelf/shop/
├── data/              the network layer: api (Retrofit + DTOs) + repositories (ADR-001), I/O on Dispatchers.IO
├── common/            money in cents (ADR-005)
├── ui/
│   ├── catalog/       CatalogViewModel (StateFlow) + CatalogScreen + ProductCard
│   ├── cart/          CartViewModel + CartBadge + CartScreen
│   ├── navigation/    the route constants (ADR-006)
│   └── theme/
├── ShopApplication.kt the dependency container (Retrofit, repositories)
└── MainActivity.kt    the NavHost + the header with the cart badge
```

The team's conventions live in [`docs/adr`](docs/adr). Review is configured in
[`.reviewgate/config.yml`](.reviewgate/config.yml). Text lives in `res/values/strings.xml` (ADR-006).
