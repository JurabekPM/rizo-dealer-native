# GitHub bilan ishlash tartibi

Asosiy branch `main`. Lokal `origin` loyiha repozitoriysiga ulangan. [DillerNative repozitoriysi](https://github.com/JurabekPM/rizo-dealer-native)

## Branch → PR → review → merge

1. **Vazifa va branch.** Chatdagi talabni aniqlashtiring va yangilangan `origin/main`dan qisqa nomli branch oching. Masalan, `fix/visit-scroll` yoki `feat/product-photos`. Odatdagi ish uchun Issue ochish yoki uning raqamini olish shart emas.
2. **O‘zgarish va tekshiruv.** Faqat vazifaga tegishli fayllarni commit qiling. Diffni ko‘rib chiqing va o‘zgarishga mos tekshiruvni bajaring. UI o‘zgarsa, tegishli ekran va qurilma holatini tekshiring.
3. **PR.** `main`ga PR oching. Unda nima o‘zgargani, kutilgan natija va tekshiruvni qisqa yozing. UI o‘zgarishida skrinshot yoki video qo‘shing. Ish davomida fikr kerak bo‘lsa Draft PR oching.
4. **Review va merge.** Zarur tekshiruvlar, jumladan **Android build and unit tests**, muvaffaqiyatli tugagach va review yakunlangach, odatda **Squash and merge** tanlang. GitHub’da PR holati `Merged` bo‘lganini tekshiring.

## Qoidalar

- `main`ga o‘zgarish PR orqali kiradi. Bir vazifa uchun bitta kichik, tushunarli PR tuting. Parallel ishlar uchun alohida worktree ajrating.
- `.github/pull_request_template.md` PR uchun qisqa andoza beradi. GitHub Actions debug APK va unit testlarni tekshiradi. Qurilma tekshiruvini PRda alohida ko‘rsating.
- Lokal sozlamalar, credential, APK va aloqasiz o‘zgarishlar diffga kirmasin. Force push va tarixni qayta yozish odatiy ish tartibiga kirmaydi.
- Muhim qaror va keyingi qadamlarni davom ettirish hujjatlariga yozing. Telefonning lokal ma’lumotlari GitHub backupiga kirmaydi.
