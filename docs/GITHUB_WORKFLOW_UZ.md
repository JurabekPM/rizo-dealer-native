# DillerNative’ni GitHub bilan olib borish

**Har vazifa yangilangan `origin/main`dan ochilgan alohida `codex/...` branchida bajariladi.** Tekshiruvdan keyin `main`ga PR ochiladi. PR GitHub’da birlashtirilgach, Android Studio nusxasi xavfsiz fast-forward orqali yangilanadi. [DillerNative repozitoriysi](https://github.com/JurabekPM/rizo-dealer-native)

## 1. Qaysi nusxada ishlaymiz

| Nusxa | Vazifasi |
| --- | --- |
| GitHub’dagi `origin/main` | Jamoaning asosiy kodi. Yangi vazifalar uning yangilangan holatidan boshlanadi. |
| `codex/...` branchidagi ishchi worktree | Kod, lokal build, test, commit va push shu nusxada bajariladi. Parallel vazifalar yoki agentlar alohida worktree’da ishlaydi. |
| Android Studio nusxasi (`AndroidStudioProjects/DealerappNative`) | GitHub’da birlashtirilgan `main` shu yerga olinadi. Qurilma sinovi kerak bo‘lsa, `app` konfiguratsiyasi orqali ulangan telefonda tekshiriladi. |

Doimiy qoidalar `AGENTS.md` va `GEMINI.md`da, qarorlar va tekshiruv natijalari `docs/PROJECT_HANDOFF_UZ.md` hamda `DAVOM_ETTIRISH_UZ.md`da saqlanadi. Talab chatda yoki mavjud Trello kartochkasida yuritiladi. GitHub Issue alohida so‘ralganda ochiladi.

## 2. Vazifani boshlash

1. Loyiha qaydini o‘qing, `git status --short --branch` va `git log -5 --oneline` bilan holatni tekshiring.
2. Natijani tekshiriladigan qilib yozing. Maket so‘ralganda avval variantlarni ko‘rsating, tanlangan maketni keyin kodga qo‘llang.
3. `origin/main`ni yangilang. Android Studio’dagi yoki boshqa ishga tegishli saqlanmagan o‘zgarishlarni asrab, vazifani yangi worktree’da bajaring.

```powershell
git status --short --branch
git fetch origin main
if ($LASTEXITCODE -ne 0) { throw 'Fetch failed' }
$taskBranch = 'codex/visit-scroll'
$taskPath = Join-Path $env:USERPROFILE '.codex/worktrees/visit-scroll/rizo-dealer-native'
git worktree add -b $taskBranch $taskPath origin/main
if ($LASTEXITCODE -ne 0) { throw 'Worktree creation failed' }
Set-Location -LiteralPath $taskPath
```

## 3. Kodni yozish va tekshirish

- Bir vazifa uchun bitta ixcham PR tuting. Ta’sirlangan rollar, ekranlar va amallarni tekshiring. UI o‘zgarishida yorug‘ va qorong‘i mavzu hamda tegishli ekran o‘lchamlarini hisobga oling.
- O‘zgarishga mos debug build, unit test va zarur bo‘lsa lintni bajaring. Qurilma tekshiruvida `adb devices -l` orqali ulangan telefonni aniqlang. Emulyator ishga tushirilmaydi. O‘tgan sinov va tekshirilmagan holatni PRga yozing.
- Commitdan oldin `git diff` va `git diff --cached`ni ko‘ring. Faqat vazifaga tegishli fayllarni stage qiling. Lokal sozlamalar, kalitlar, shaxsiy ma’lumotlar va APK commitga kirmasin.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
# Vazifaga tegishli bo‘lsa: .\gradlew.bat :app:lintRelease
git diff --check
git diff --cached --check
```

## 4. Pull request ochish va yangilash

- Tekshiruvdan o‘tgan commitni `git push -u origin codex/visit-scroll` kabi buyruq bilan GitHub’dagi vazifa branchiga yuboring. PR’da **base `main`**, **compare `codex/...`** tanlanadi. Odatda **Draft PR** bilan boshlang.
- Tavsifda o‘zgarish, tekshiruv natijasi va qolgan sinovlar yoziladi. UI o‘zgarishiga mos skrinshot yoki video qo‘shing. Tuzatish kerak bo‘lsa, shu branchga yangi commit yuboring. O‘sha PR yangilanadi.
- [Android CI](../.github/workflows/android.yml) `main`ga ochilgan PR va `main` pushida debug APK hamda unit testlarni tekshiradi. Qurilma sinovi PR’da alohida qayd etiladi.

## 5. Merge qilish

1. PR’ning **Files changed** bo‘limida o‘zgarish doirasini, **Checks** bo‘limida barcha tegishli tekshiruvlarni ko‘ring. CI xatosini logdan aniqlab, tuzatishni shu PR’da qayta tekshiring.
2. Tayyor Draft PR’ni **Ready for review** holatiga o‘tkazing. Review, tekshiruv va konflikt holatini ko‘rib, merge topshirig‘i berilganda GitHub’dagi **Merge pull request** amalini ishlating. Yakunda PR holati **Merged** ekanini tekshiring.
3. PR’lar bir-biriga bog‘liq bo‘lsa, avval asos bo‘ladiganini merge qiling. So‘ng keyingisining base branchini, diffini va CI natijasini qayta tekshiring.
4. Regressiya aniqlansa, tuzatish yoki `revert` uchun yangi `codex/...` branchi va PR oching. `main`ga o‘zgarish GitHub’dagi PR orqali kiradi.

## 6. Android Studio nusxasini yangilash

PR **Merged** bo‘lganidan keyin Android Studio nusxasidagi lokal branch va o‘zgarishlarni tekshiring. Mahalliy `main` toza bo‘lsa va `origin/main`ning ajdodi bo‘lsa, fast-forward qiling. Saqlanmagan tahrirlar yoki alohida lokal commitlar bo‘lsa, ularni asrab, yangilanishni shu nusxada to‘xtating.

```powershell
$studioPath = Join-Path $env:USERPROFILE 'AndroidStudioProjects/DealerappNative'
Set-Location -LiteralPath $studioPath
$studioBranch = git branch --show-current
if ($LASTEXITCODE -ne 0 -or $studioBranch -ne 'main') { throw 'Studio branch is not main' }
$studioStatus = git status --porcelain
if ($LASTEXITCODE -ne 0 -or $studioStatus) { throw 'Studio checkout is not clean' }
git fetch origin main
if ($LASTEXITCODE -ne 0) { throw 'Fetch failed' }
git merge-base --is-ancestor HEAD origin/main
if ($LASTEXITCODE -ne 0) { throw 'Studio main has separate local commits' }
git merge --ff-only origin/main
if ($LASTEXITCODE -ne 0) { throw 'Fast-forward failed' }
git log -1 --oneline
```
