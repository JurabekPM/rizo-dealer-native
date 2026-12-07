# GitHub bilan ishlash tartibi

Asosiy branch `main`. Lokal `origin` loyiha repozitoriysiga ulangan. [DillerNative repozitoriysi](https://github.com/JurabekPM/rizo-dealer-native)

## Issue → branch → PR → merge

1. **Issue.** Mavjud ochiq masalalarni qidiring. Har bir mustaqil vazifaga bitta Issue oching. Muammo, kutilgan natija, qabul mezonlari va tegishli maketni yozing. Qaror va aniqliklarni shu Issue’da saqlang.
2. **Branch.** Yangilangan `origin/main`dan qisqa nom bilan branch oching. Masalan, `fix/42-visit-scroll` yoki `feat/43-product-photos`. Parallel ishga alohida worktree ajrating.
3. **Kod va tekshiruv.** Faqat shu vazifadagi o‘zgarishlarni commit qiling. Build va kerakli testlarni bajaring. Lokal sozlamalar, credential, APK va aloqasiz o‘zgarishlar diffga kirmasin.
4. **PR.** Vazifa branchini `origin`ga yuboring va `main`ga PR oching. Tayyorlanayotgan PR uchun Draft holatini ishlating. Tayyor PR tavsifiga `Closes #42`, o‘zgarishlar va test dalilini kiriting. UI PRga zarur skrinshot yoki video qo‘shing.
5. **Ko‘rib chiqish.** GitHub Actions’dagi **Android build and unit tests** tekshiruvi tugashini kuting. Zarur bo‘lsa telefon/planshet sinovini alohida yozing. Ochiq izoh va konfliktlarni hal qiling.
6. **Merge.** PR tayyorligi va mas’ul tasdiqlari tekshirilgach, odatda **Squash and merge** tanlang. Bog‘langan Issue `Closes` orqali yopilganini va PR holati `Merged` bo‘lganini GitHub’da tekshiring. Lokal nusxani toza holatda yangilang.

Pull request shabloni va Issues uchun **Xato** hamda **Yangi talab** shablonlari `.github/` ichida. GitHub Actions debug APK va unit testlarni tekshiradi. Qurilma testlarini PRda alohida ko‘rsating.

## Qoidalar

- `main`ga o‘zgarish PR orqali kiradi. Force push va tarixni qayta yozish odatiy ish tartibiga kirmaydi.
- Administrator branch himoyasi qo‘ysa, PR va CI tekshiruvini majburiy qilishi mumkin. Review talabi jamoada PR muallifidan boshqa tekshiruvchi borligiga moslansin. Avval GitHub’da birinchi CI muvaffaqiyatli ishga tushganini tasdiqlang.
- Brauzer yoki `gh auth login` orqali GitHub’ga kiring. Token yoki parolni chatga, repo fayliga yoki buyruq logiga yozmang.
- Telefonning lokal ma’lumotlari GitHub backupiga kirmaydi. Muhim loyiha kontekstini loyiha handoff fayllarida saqlang.
