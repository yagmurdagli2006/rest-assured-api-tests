# Rest Assured API Otomatik Regresyon Testleri

Yazılım Test Mühendisliği proje ödevi. [JSONPlaceholder](https://jsonplaceholder.typicode.com) örnek REST servisi için **Java 17 + Maven + JUnit 5 + Rest Assured** ile yazılmış otomatik regresyon testleri.

**Hazırlayan:** Yağmur Dağlı (24083006)

## Ödev gereksinimlerinin karşılanması

| Gereksinim | Nerede |
|---|---|
| Status code kontrolü | Tüm testler (`statusCode(200/201/404)`) |
| Response body içinde beklenen değer kontrolleri | `body("title", equalTo(...))`, `everyItem(...)`, POJO karşılaştırması |
| x süre altında cevap kontrolü | `BaseApiTest.responseTimeSpec` → her testte `.spec(responseTimeSpec)` (varsayılan 3000 ms) |
| GET örneği | `GetPostsTests` |
| POST örneği + request body | `CreatePostTests` (POJO ve Map ile JSON body) |

## Proje yapısı

```
src/test/java/com/yagmurdagli/apitests
├── config/TestConfig.java      → base URI ve maksimum cevap süresi (komut satırından değiştirilebilir)
├── base/BaseApiTest.java       → ortak Request/Response Specification'lar
├── model/Post.java             → istek/cevap veri modeli (POJO)
├── data/PostTestData.java      → test verileri, testlerden ayrı
└── tests/
    ├── GetPostsTests.java      → GET: tekil kayıt, şema, parametreli, filtreleme, 404
    └── CreatePostTests.java    → POST: POJO body, deserialization, Map body
src/test/resources/schemas/post-schema.json → JSON şema (sözleşme) doğrulaması
.github/workflows/api-tests.yml             → her push'ta ve her gün otomatik koşu (CI)
```

## Uygulanan iyi pratikler

- **Given / When / Then** (BDD) yazım stili ile okunabilir testler
- Tekrarlanan ayarların **RequestSpecification / ResponseSpecification** ile tek yerde toplanması
- Test verisinin ve konfigürasyonun koddan ayrılması
- **POJO** ile tip güvenli request/response
- **JSON Schema** ile sözleşme (contract) doğrulaması
- **Parametreli testler** (`@ParameterizedTest`) ile aynı senaryonun farklı verilerle koşulması
- **Negatif senaryo** (olmayan kayıt → 404)
- `@Tag("smoke")` / `@Tag("regression")` ile test gruplama
- Hata durumunda istek/cevabın otomatik loglanması
- GitHub Actions ile **zamanlanmış regresyon** koşusu

## Çalıştırma

Gereksinimler: JDK 17+, Maven 3.8+

```bash
mvn test                                   # tüm testler
mvn test -Dgroups=smoke                    # sadece smoke testleri
mvn test -Dtest=CreatePostTests            # tek bir sınıf
mvn test -Dmax.response.time.ms=1500       # süre eşiğini değiştir
```

Raporlar: `target/surefire-reports/`

## Sunum

Sunum dosyası: [`sunum/Yazilim_Test_Muhendisligi_Sunum.pptx`](sunum/)
