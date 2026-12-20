# Лаб 15 — Git workflow, PR review, CI

О.Дэлгэрмаа

Оюутны код: B232270024

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026)

## Java ба Maven

```text
openjdk version "17.0.19" 2026-04-21
OpenJDK Runtime Environment (build 17.0.19+10-1-deb12u2-Debian)
OpenJDK 64-Bit Server VM (build 17.0.19+10-1-deb12u2-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 17.0.19, vendor: Debian, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.121+deb13-amd64", arch: "amd64", family: "unix"
```

## CI-ийн хаалганууд

1. Checkstyle — кодын хэв маяг
2. Surefire — JUnit 5 тестүүд
3. JaCoCo — шугамын хамралт 80%-иас доошгүй

## Хэсэг 1

`main` branch-д идэвхтэй branch ruleset ашигласан.

- Deletion blocked
- Non-fast-forward blocked
- Pull Request шаардлагатай
- Required approvals: 0
- Required status check: `build`
- Strict status checks
- Branches must be up to date
- Bypass actors: хоосон
- Force push blocked

Шууд push-ын үед `GH013: Repository rule violations found` гараад `Changes must be made through a pull request` болон `Required status check "build" is expected` гэсэн татгалзсан мессежийг `results/direct-push-rejected.txt`-д хадгалсан.

## PR #1

PR: https://github.com/Delgermaa12/lab15/pull/1

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| `multiply` дээр `int` overflow нь чимээгүйгээр буруу утга буцааж магадгүй | Зөв байдал / BVA | Зассан: `Math.multiplyExact` ашигласан |
| `divide(Integer.MIN_VALUE, -1)` overflow | Зөв байдал / Онцгой тохиолдол | Зассан: ArithmeticException ба тест нэмсэн |
| `divideByZeroThrows` exception-ийн мессежийг шалгаагүй | Тестүүд / сул тест | Зассан: мессежийг шалгах нэмж тусгасан |

## PR #2

PR: https://github.com/Delgermaa12/lab15/pull/2

Эхний commit-д Checkstyle-ын жинхэнэ улаан мөрүүд:

- `Name 'Percent_Of' must match pattern`
- `'if' construct must use '{}'s`
- `'*' is not followed by whitespace`
- `'*' is not preceded with whitespace`
- `'/' is not followed by whitespace`
- `'/' is not preceded with whitespace`
- `You have 6 Checkstyle violations`

Жагсаалтын лог `results/pr2-1-checkstyle.txt`-д байна.

Checkstyle зассаны дараах JaCoCo улаан мөр:

- `Rule violated for bundle lab15-review-ci: lines covered ratio is 0.75, but expected minimum is 0.80`

Лог `results/pr2-2-coverage.txt`-д байна.

Сүүлчийн commit-д `percentOf`-ийн энгийн, сөрөг ба 0 хуваарьтай тестүүд нэмж, JaCoCo 80%-ийн хаалгыг давсан.
Ногоон локал лог `results/pr2-3-green.txt`-д байна.

Эхний логт JaCoCo гараагүй, учир нь Checkstyle `validate` lifecycle үе шатанд эхлээд унадаг.
Maven validate амжилтгүй бол тест болон JaCoCo-ийн `verify` үе шат руу дамждаггүй.

## Дүгнэлт

Review нь автоматаар мөрөнд илрэхгүй хязгаарын утга, exception-ийн мессеж, чимээгүй overflow болон сул тестүүдийг олж, CI-д нэвтрэхээс өмнө анхаарууллаа.
CI нь кодын хэв маяг, тестийн амжилт, хамралтын босгыг автоматаар шалгаж хүний анзаарахгүй нуугдаж болох зөрчилүүдийг барьсан.
CI нь бизнесийн шаардлагын утга учир эсвэл review хийх үед хэн зөвшөөрөх ёстой гэсэн шийдвэрийг орлуулж чадахгүй.
Жижиг PR болгон хурдан шалгах, тодорхой тест нэмэх, CI ногоон болтол merge хийх зарчимыг туршлагаар батлав.
Review ба CI-ийг нэг нэгнээс нь тусгаарлан ашиглахгүй, хоёуланг нь шаардлагатай мөчлөг болгон курсын төслүүдэд хэрэглэх болно.
