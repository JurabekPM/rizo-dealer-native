# Dealer app Native — Gemini uchun kirish yo‘riqnomasi

Yangilangan: **2026-10-22, Asia/Tashkent**.

Bu mavjud Android loyihasini davom ettirish uchun yo‘riqnoma. Ilovani qaytadan qurish topshirig‘i emas.
Foydalanuvchi bilan **o‘zbekcha**, ilova ichidagi mavjud yozuvlarda esa **ruscha** ishlang.

## Avval o‘qing

1. `AGENTS.md` — qisqa loyiha qoidalari va buzilmasligi kerak bo‘lgan talablar.
2. `docs/PROJECT_HANDOFF_UZ.md` — ekranlar, ma’lumotlar, logika, cheklovlar.
3. `docs/PROJECT_MAP.md` — vazifaga mos kod fayllarini topish uchun xarita.
4. `docs/REGRESSION_CHECKLIST_UZ.md` — o‘zgarishdan keyin aynan nima tekshiriladi.

Hamma kodni har safar o‘qimang: shu hujjatlardan tegishli oqimni toping, so‘ng o‘zgartiriladigan fayl, uning chaqiruvchilari, modeli va testlarini o‘qing.
Bu fayl Android Studio tomonidan avtomatik o‘qilgan deb taxmin qilmang. Kerak bo‘lsa foydalanuvchidan uni chat kontekstiga qo‘shishni so‘rang.

## Ish tartibi

- Avval vazifani tushuning, mavjud ishlashni koddan aniqlang; keyin eng kichik zarur o‘zgarishni qiling.
- Yangi ekran `screens/` ichida alohida `.kt`; umumiy UI `ui/components/`; ma’lumotlar `data/`; qoidalar `model/`.
- Admin va Agent boshqa navigatsiyaga ega. Umumiy komponent o‘zgarsa **ikkala rolga** ta’sirini tekshiring.
- Foydalanuvchi boshqacha demagan joyda Figma/mavjud tasdiqlangan dizaynni saqlang. Rang, o‘lcham, radius, ikonka yoki shriftni taxmin bilan almashtirmang.
- Hozirgi dizaynda aniq nomlar Semibold, yordamchi yozuvlar Medium. Eski Figma izohlaridagi Regular vaznini avtomatik qaytarmang.
- Faqat ishlaydigan card/buttonlarda `softCardPress` ishlating; global ripple/hover qo‘shmang.
- Ro‘yxat scrolli, qidiruv, tab, pager, Back va shared animation kalitlarini saqlang.
- `SharedPreferences` nomlari/JSON maydonlari va store/visit ID larini migratsiyasiz o‘zgartirmang. Ma’lumotlarni tozalash bilan muammoni yashirmang.
- Backend, DI, yangi navigatsiya kutubxonasi, dependencies yoki keng refaktorni alohida topshiriqsiz qo‘shmang.
- Kichik vazifani tez bitiring, lekin build va zarur tekshiruvni o‘tkazib yubormang. Natijani 2–5 qisqa gapda o‘zbekcha ayting.

## Eng muhim joriy holat

- Admin: Визиты / Заявки / Доставки / Инкассация / Меню.
- Agent: Визиты / Магазины / Статистика / История / Меню. Eski Home hozir Статистика.
- Agent vizit vaqti «Начать визит» bosilgan paytdan boshlanadi; 00:00 dan emas. Yakunlanganini qayta boshlatmang.
- Agent yangi qaytarishni faol vizit ichida qiladi. Admin ham shu umumiy qaytarish formasidan foydalanadi.
- Sabab alohida forma kartasi emas: tovarlardan keyin «Возвратить» bosilsa sheet; yakuniy tasdiqdan keyingina saqlash.
- Admin Menu → Возвраты → oy → hujjatlar → details. «Причины возврата» **shu Возвраты ichida**; menyuda alohida emas.
- Agent История → Ревизия: oy kartasida reviziyalar **soni**. Oy ichida do‘kon nomi/manzili/saldo summasi; «Сальдо магазина» yozuvi **yo‘q**. Admin reviziya kartasida yozuv saqlangan.
- Agent История: «История инкассации»; «План заявки» ko‘rinmaydi, «История продаж» qolgan.
- Xarita Agentda ishlaydi, ammo manzil tahriri yo‘q. Faqat Admin Menu → Магазин xaritasida qalamcha bilan tahrir bor. Eski “Agent xaritasi ochilmaydi” talabi eskirgan.

## Tekshirish

Windows PowerShell, loyiha ildizida:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest --offline --no-configuration-cache
```

2026-10-22 topshirish holati: **build muvaffaqiyatli, 57 unit test, 0 xato**, APK Wi-Fi ulangan Samsung SM_S916N ga o‘rnatilgan.
Bu barcha UI oqimlari qurilmada avtomatik tekshirildi yoki FPS o‘lchandi degani emas. Foydalanuvchi ekranlarni o‘zi tekshiradi.
ADB transport raqamini har safar qayta aniqlang; eski 1/8 raqamiga ishonmang.

Kod manba haqiqatidir; hujjat undan farq qilsa avval tekshiring. Yangi topshiriq oldingi talabni almashtirishi mumkin; eskisini bilib-bilmasdan qaytarmang.

## GitHub workflow — 2026-12-08

- Start new tasks from updated `origin/main` in separate `codex/...` worktrees. Parallel agents use separate worktrees. Track requirements in chat or an existing task card. Create a GitHub Issue only when requested.
- Push scoped commits to the task branch and normally start with a Draft PR against `main`. Record the result, passed checks and outstanding verification in the PR. Use the same PR for fixes. Review **Files changed** and **Checks**, then use GitHub’s **Merge pull request** when authorized and ready.
- After GitHub shows **Merged**, fast-forward the clean Android Studio `main` checkout only when its HEAD is an ancestor of `origin/main`. Preserve unrelated edits and local commits. See `docs/GITHUB_WORKFLOW_UZ.md`.

## 2026-10-24: Agent Заявка

Agent → Визиты → do‘kon → Заявка yaratish qo‘shilgan; yangi navigation tabi yo‘q. Faqat faol vizitda saqlash/tahrirlash, yakunlanganda read-only. AgentVisitSessions.requests / agent_visit_requests lokal hujjati; save Request resultini qo‘shadi, vizitni yakunlamaydi. Picker tranzaksion, history/sales o‘z record summalari va yaratilgan sanasidan foydalanadi. Tafsilot: handoff §11. Joriy build va 62 test o‘tdi; UI sinovini foydalanuvchi qiladi.

Mahsulot tanlash oynasi keyin Figma eksportidagi aniq qiymatlarga qayta moslandi: ichki X, done_all, narx+mavjudlik, badge, chegirma va asl5 rasm. RequestPickerDesign qidiruv/body uchun Regularni saqlaydi; keyingi foydalanuvchi tuzatishi: mahsulot nomi Medium15/20, sonli narx Semibold16/22, UZS/шт13/18 hozir narx bilan bir xil qora. В наличии yozuvi yo‘q; faqat tugaganda Нет в наличии va + yo‘q. Boshqa ekranlarni o‘zgartirmang. Request katalog22 pozitsiya, eski20 indeks saqlangan. Yangi unit test bilan jami63 ta o‘tdi.

Pickerda mavjud mahsulotlar avval, tugaganlar oxirida. Yuqoridagi done_all/«Выбрано»/«Показать» qatori va selected-only UI filtri foydalanuvchi talabiga ko‘ra olib tashlandi; qidiruv va draft saqlangan. Faqat pastda doimiy son va jami (0 ham) turadi, shu sabab birinchi/oxirgi tanlovda list viewporti sakramaydi. Продолжить cart reviewga o‘tadi; yana Добавить orqali tanlovni davom ettirish mumkin. Thumbnail1dp chegara va butun draftdan Long total saqlangan.

Picker: rasm48/nom max2 qator/chegirma yuqorida; narx va120×40dp counter alohida to‘liq kenglikdagi pastki qatorda (tor title ustunida emas). Narx16/22 va UZS/шт13/18 bir xil qora. Bo‘sh, mavjud cardning istalgan joyi yoki + bosilsa1 dona; tanlanganda faqat counter/son bosiladi. + doim40dp va22dp belgi, joyi o‘zgarmaydi. Fon300ms chapga yoyilib/yig‘iladi, prefix fade/slide draw-only; son40×40 slotda markazda, SizeTransform yo‘q, increase yuqoriga/decrease pastga320ms. Faqat son bulk sheetni ochadi. Step latest draft va stock cap; IME inline tapda o‘zgarmaydi. Post-selection zayavka review va Admin/Return o‘zgarmagan.

Inline miqdor tekshiruvi: debug build va 68 unit test muvaffaqiyatli, 0 xato. Qurilma UIini foydalanuvchi tekshiradi.

## 2026-10-26: Qaytarish mahsulot tanlashi ham yangi uslubda

ReturnProductPickerScreen Agent Visit/Return, Admin Visit/Return va Admin Menu/Returns/Create uchun bitta umumiy oyna. Request bilan Header/Footer/Card/Counter/Thumbnail/QuantitySheet ko‘rinishi qayta ishlatiladi; PickerProduct faqat readonly UI contract, qaytarish stock=available/barcode=id. Hech qachon Request stock/normalizerini Returnga ishlatmang. Return draft+step+total o‘z normalizeridan; bulk maxDigits2 va stockLabel=Можно вернуть. Manba sana/originalQuantity/qoldiq ko‘rinadi. Bo‘sh tanlovni Подтвердить bilan qaytarish saqlangan (cartni tozalash); Request Continue esa0da o‘chiq. Back/dismiss tashqi formani o‘zgartirmaydi. VisitReturnScreen, reason/save/session/history va tanlashdan keyingi formalar o‘zgarmagan. Qurilma UIini foydalanuvchi tekshiradi.

2026-10-26 validation: assembleDebug and 70 unit tests passed, 0 failures. User performs device UI checks.

## 2026-10-26: Внеплановые va visit scroll

Handoff §12 va figma-reference/agent-unplanned/ ni o‘qing. Agent Visits → Внеплановые → Визит/Заявка/Инкассация → physical store tanlash. Startdan oldin yozuv yo‘q; actual Start yangi unplanned-UUID session va agent_unplanned_visits snapshot yozadi. Eski store/session IDni qayta ishlatib ma’lumotni bosmang. Turli do‘konlarda parallel active vizitlar mumkin; finished/no-work qoidalari saqlangan. Optional collectionAmount UZS, active-only; save visitni tugatmaydi. History/physical-store filters/monthly sales yangi IDlarni ham ko‘radi. Agent map readonly.

Visit icons barcha operationlarda bir xil badge; faqat yozilgan results shared. Operation arrows olib tashlangan, menu arrows qolgan. VisitsListState AgentScreen’da, fixture ID tartibi saveable, card enrichment memoized. SharedTransitionLayout har doim shu hierarchyda qoladi;600ms keyin faqat preparedId/shared modifierlar bo‘shaydi. LazyListState lookahead ichida bo‘lgandan keyin hostni olib tashlamang: bu scroll hisobini to‘xtatadi. Oldingi logika va shared ko‘rinishlarni tasodifan qaytarmang. UI sinovi foydalanuvchining o‘zida.

2026-10-26 final validation: assembleDebug and 76 unit tests passed (0 failures, 0 errors); installed to Samsung SM_S916N with install -r. Device UI/FPS checks remain for the user.

## Vizit scroll tuzatishi — 2026-10-26

Handoff §12 oxiridagi sabab va evidencega qarang. Timerdan keyin SharedTransitionLayoutni butunlay olib tashlash noto‘g‘ri edi: LazyListState lookahead holati saqlanib scroll to‘xtab qolgan. Doimiy hostni saqlang, faqat shared ID/modifierlarni600ms keyin bo‘shating; movable list/reparenting yo‘q. Oldingi76 unit test va Samsungda2 isolated Android regression o‘tdi. Oldingi APKda shu test real forward-scroll xatosini takrorladi. Foydalanuvchi ruxsati bilan haqiqiy Agent card/request/Back va Phone Link scroll ham tekshirildi; session/preferences almashtirilmadi.

## 2026-10-27: vizit fotosi va HH:mm:ss

Faol vizitdagi Добавить фото to‘g‘ridan-to‘g‘ri kamerani ochadi; galereya/source sheet olib tashlangan. VisitPhotoAdder: TakePicture/vaqtinchalik per-file grant, saveable pending URI. VisitCameraPhotos filesDir/visit_photos/camera va cheklangan exported=false FileProvider bilan full-resolution rasm saqlaydi. Cancel/empty/errorda result/foto yozilmaydi;6-limit va active-only/history readonly saqlangan. KameraX/dependencies/runtime camera permission qo‘shmang. formatVisitElapsed: doim00:00:00, actual elapsed millis,24soatda wrap yo‘q; finished/history status qatorlarini bu task uchun o‘zgartirmang. Handoff §13.79 unit+3 native storage/contract testi o‘tdi, real kamera UI/shutter sinovi foydalanuvchiga qolgan.

## 2026-10-27: parallel vizitlar va yangi statuslar

Foydalanuvchi global bitta-active cheklovini bekor qildi. Turli do‘konlardagi bir nechta session active bo‘lishi va alohida yakunlanishi mumkin; vaqt/izoh/rasm/result shu visit IDda. Bir physical storega ikki active session yo‘q; finished ID qayta boshlanmaydi. activeVisitIds/activeStoreIds to‘plamlar, singular activeStoreId biznes qoidasi yo‘q. UI: Новый (gray), Активный (blue), Завершено/Попытка saqlangan. NotVisited enum nomi eski fixture/caller mosligi uchun saqlangan, UI Не посещено ko‘rsatmaydi. VisitPhotoAdderda galereya kodi yo‘q, Add to‘g‘ridan-to‘g‘ri kamera; eski photos o‘chirilmaydi.82 unit+5 native (2 isolated parallel-store/session +3 camera storage) o‘tdi. Handoff §14.


## 2026-10-28: Admin profil qalamchasi

Admin Menu tepasidagi qalamcha DealerProfileScreenni ochadi (Chrome legal entity form mobile adaptation). Handoff §15. Yangi administrator_dealer_profile namespace; Savegacha draft, Back cancel. INN qo‘lda, backend lookup yo‘q. Company valyuta/tarif/price metadata hisob-kitobni o‘zgartirmaydi. Logo/photo/UzQR OpenDocument5MB; VISIT kamera-only qoidasi o‘zgarmagan. Map faqat profile drafti, OSRM/GPS/store prefsga tegmaydi. Haqiqiy UI sinovi foydalanuvchida.


## 2026-10-28: Admin profil ikki tabli

Menyu yuqori profil qatori va qalamchasi → AdminProfileScreen: Физические лица (admin self, default) / Юридические лица (mavjud diler formasi). Handoff §16 overrides §15 entry. Bitta Save ikkala draftni validate qilib bir SharedPreferences.Editor bilan saqlaydi: administrator_dealer_profile/profile unchanged + new administrator key. Back cancels both, switch/pager/map/rotation keeps drafts/list states. Name/phone Admin Menu’da yangilanadi; Agent o‘zgarmaydi. Role/company readonly, password/access flags yo‘q. Tabs oq indikator pagerdan, hover yo‘q.


## Latest 2026-10-28: Fizicheskie litsa is a PEOPLE DIRECTORY

Handoff §17 overrides §16 direct-self-tab/global Save. Personal tab:10 fictional staff/all10 source roles, search/add/card edit. Each person Save persists its own directory change and returns; legal has separate Save and unsaved draft remains. people JSON added in administrator_dealer_profile, legacy administrator snapshot kept in sync for current-administrator only. Editing others never changes Menu identity. No auth/permission/backend changes.


## 2026-10-28 profile latest: view before edit

Handoff §18. Both existing person and legal entity open readonly details. Pencil alone mounts fields; Save returns to updated details; Back while editing cancels into view; Back from view returns to directory. New-person creation directly opens form. Compact neutral ProfileDesign is profile-local; directory Add now top beside count, no big bottom button. Saved IDs/JSON/roles/Agent flows unchanged.


## 2026-10-28: people photo/collapsing header

Handoff §19. Optional AdminPersonalProfile.photoUri backward compatible; editor-only OpenDocument5MB, draft until Save. Photo displayed in employee list/details and current-admin Menu only; Visit still camera-only. AdminPeopleHeader: enterAlways92dp collapse (search48/actions44), AppBar inline search/X, left title, tabs pinned outside collapse. Query/list/header hoisted; no per-card scroll observers. Other screens/persistence identities unchanged.


## 2026-10-28: do‘kon o‘zaro hisob-kitob tarixi

Handoff §21. Admin/Agent store+visit details → История взаиморасчётов, beside saldo. Shared StoreActionsHost dialog keeps underlying UI mounted. Read-only local records + per-store fixtures, physical ID links (including unplanned UUID), no account recalculation/schema change/new service. Requests remain neutral, not posted sales; USD/UZS separate. Old collection date says Дата визита. Payment title is generic Оплата; name/status separate. No Запросить сверку. Filters + expandable lines in StoreStatementScreen/components. Do not construct AgentVisitSessions just to read history.


## Statement design — latest

Handoff §22. StatementDesign is LOCAL; context card now scrolls with history. Filters use top Reset + fixed bottom Apply, explicit Указать даты, lighter selection and medium/semibold charcoal text. Do not restore duplicate period labels or change ledger data/filter semantics. Other app styles unchanged.


## Latest statement / Market reference adaptation

Handoff §23: fixed store AppBar; native enterAlways pill filters reappear on slight reverse scroll. Overview/address/count only in list top. History grouped by Tashkent month but each row remains lazy. Exact per-currency activity totals (Order/Payment/Return), no remaining-debt inference; Request unposted. model/StatementOverview.kt + StatementOverviewTest; ui/components/StoreStatementOverview.kt, StoreStatementHeader.kt. Existing filter sheet and reader unchanged.


## Latest statement pinning/toggles correction

Handoff §24 overrides §23: store icon/name/address +32dp optical filter chips pinned, NO enterAlways/nestedScroll on statement. Tiles only at top; no duplicate identity or За весь период/count bar. Small total count in first month heading. Independent operation Set filters (OR), date/currency AND; second tap removes a type, date chip repeat clears date. Figma metrics documented in figma-reference/store-statement/market-filters.md. No persisted financial schema changes.


## Latest statement colors/count

Handoff §25: Order red, Payment green, Return blue in summary + row titles/amounts; Request neutral. Overall count is a small Всего операций/Найдено операций caption below summary, never beside any month. Filters/AppBar stay pinned; data/money/filter logic unchanged.


## Latest statement summary correction

Handoff §26: Order BLUE, Return RED, Payment GREEN. Type chips affect list/count only; summary ignores type selection but respects date/currency (statementOverviewTotals). Do not derive cards from the already type-filtered visible list; this incorrectly zeroes other cards. Existing financial records/signs unchanged.


Latest statement row formatting: no + prefix on payment/return amounts; negative Order minus remains. Display-only, no amount/direction changes. Handoff §27.


## 2026-11-06: Agent statistikasi oylik rejalari

Handoff §28. Ariza va inkassatsiya kartalarida bittadan oylik reja foizi. Kartadagi katta summa sana filtri bo‘yicha. Foiz oy boshidan filtr oxiri yoki bugungacha tasdiqlangan namuna USD summasidan hisoblanadi. Kartalar statik, arizalar soni va kassa tafsilotlari chiqarilmaydi. StatisticsPeriodTest oylik hisob va filtr chegaralarini tekshiradi.
