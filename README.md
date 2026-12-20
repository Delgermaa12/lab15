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
`results/versions.txt` болон `results/mvn-verify-start.txt` нь хамгаалалт асаахаас өмнөх starter commit-д main руу шууд орсон тул PR-аар ороогүй; бусад үр дүн PR-уудаар нэмэгдсэн.

## PR #1

PR: https://github.com/Delgermaa12/lab15/pull/1

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| `multiply(Integer.MIN_VALUE, -1)` overflow-ын тусгай тест дутуу | Зөв байдал / BVA | Дараах засварын PR #5-д `ArithmeticException` шалгах тест нэмсэн |
| `divideByZeroThrows` exception-ийн төрөл, мессежийг шалгаж байгаа эсэх | Тестүүд / сул тест | Худал дохио байв: PR #1-ийн тест хоёуланг нь шалгаж байсан |

PR #1-д хоёр inline сэтгэгдэл болон хоёуланд нь хариулт бий. Гэхдээ PR-ыг нээснээс merge хийх хүртэл 7 минут орчим байсан тул ганцаарчилсан хувилбарын 1 цагийн завсарлага биелээгүй. Эхний хариултад MIN_VALUE үржүүлэлтийн тест нэмсэн гэж бичсэн боловч тухайн PR1 commit-д энэ яг тохиолдлын тест байгаагүй; үүнийг PR #5-д бодитоор нэмэв. Inline сэтгэгдлүүдийн нэг нь бодит олдвор биш тул хоёр бодит олдворын шаардлага бүрэн хангагдсан гэж үзэхгүй. AI review-г merge-ийн өмнө хийгээгүй; дараах шалгалтыг [review-ai.md](./review-ai.md)-д retrospective review гэж тэмдэглэв.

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

### PR #2-ын дараах review

PR #2 merge болсны дараа, нэг цагийн завсарлага авч `review-checklist.md`-ийн зургаан чиглэлээр diff-ийг шалгасан. Review олдворуудыг PR #2-ын Files changed хэсэгт мөрөн дээр inline тэмдэглэсэн.

**Багшид тайлбар:** PR #2-ыг merge хийхээс өмнө review хийх ёстой байсныг эхний удаа орхигдуулж merge хийсэн. Үүнийг анзаарсны дараа нэг цаг завсарлаад diff-ийг шалгасан боловч тэр үед PR аль хэдийн merge болсон байв. Иймээс хоёр inline олдворыг merged PR дээр тэмдэглэж, засварыг PR #6-д тусад нь оруулсан. Энэ дараах review нь анхны merge-ийн өмнөх review шаардлагыг нөхөж орлохгүй гэдгийг ойлгож байна.

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| Бутархай хувь (жишээ нь `1 / 3`) болон `double`-ийн зөвшөөрөх зөрүүг тестлээгүй | Тестүүд / нарийвчлал | Засварын PR #6-д epsilon-тэй тест нэмсэн |
| Хоёр оролт хоёулаа сөрөг үеийн тэмдгийн үр дүн тестлэгдээгүй | Зөв байдал / BVA | Засварын PR #6-д эерэг үр дүнг шалгах тест нэмсэн |

Уншигдах байдал, API-ийн байрлал, аюулгүй байдлын checklist-ээр нэмэлт олдвор илрээгүй. PR #2-ын CI түүх улаан → улаан → ногоон бөгөөд тайлбар, commit мессежүүд ойлгомжтой байсан; харин энэ review нь merge-ийн дараа хийгдсэн тул PR #2-ын анхны merge-ийн өмнөх review шаардлагыг нөхөж орлохгүй. Follow-up PR #6-ын diff-ийг зургаан чиглэлээр review хийсэн; GitHub `build` job ямар ч алхам ажиллуулаагүй, log-гүй `failure` болсон тул merge хийгээгүй. Локал `mvn -B verify` 17 тест, Checkstyle болон JaCoCo-г амжилттай давсан; PR #6-г merge хийхийн өмнө GitHub-ийн required check ногоон болох шаардлагатай.

## Дүгнэлт

PR #1-ийн diff жижиг байсан бөгөөд CI ногоон шалгалтын дараа merge хийгдсэн.
Review-ийн хоёр inline сэтгэгдлийн нэг нь бодит тестийн цоорхойг заасан, нөгөө нь одоо байсан тестийг анзаараагүй худал дохио байв.
Хариултууд бичигдсэн боловч ганцаарчилсан зааврын нэг цагийн завсарлага биелээгүй.
Тиймээс энэ PR-ын review процесс бүх шалгуурыг бүрэн хангасан гэж хэлэх боломжгүй.
CI нь хэв маяг, тест, хамралтын босгыг давтагдах байдлаар шалгаж улаан commit-уудаар аль хаалга зогсоосныг харуулсан.
Харин CI нь requirement зөв ойлгогдсон эсэхийг шийдэхгүй тул хүний review-г орлохгүй.
Энэ туршлага жижиг PR, хурдан CI эргэлтийн ач холбогдлыг харуулсан ч review хийх хугацааг хэт яаруулсан.
Цаашдын курсын төслүүдэд CI-г тогтмол хэрэглэж, review-д хангалттай хугацаа төлөвлөнө.
