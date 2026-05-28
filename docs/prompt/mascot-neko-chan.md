# Mascot Prompt: Neko-chan

Dokumen ini berisi prompt modular untuk generate ilustrasi maskot Neko-chan
menggunakan AI image generator (Midjourney, DALL-E 3, Adobe Firefly, Stable Diffusion, dll).

Cara pakai: ambil **Base Prompt**, lalu tambahkan satu blok dari masing-masing
kategori (Pose, Expression, Accessories, Context/Background). Gabungkan menjadi
satu prompt, atau gunakan **Ready-to-Use Prompts** di bagian bawah langsung.

---

## Usage in Jetpack Compose

Setelah generate, simpan aset di `res/drawable/` (vector) atau `res/drawable-{density}/` (PNG).

Naming convention:
```
res/drawable/neko_happy.xml         // onboarding slide 1, login, home empty state
res/drawable/neko_curious.xml       // slide 2, accounts/goals/household empty state
res/drawable/neko_celebrate.xml     // slide 3, add account header, gamification hero
res/drawable/neko_wave.xml          // logout confirmation dialog
res/drawable/neko_small.xml         // 80dp variant untuk gamification hero card
```

Penggunaan di Compose:
```kotlin
Image(
    painter = painterResource(id = R.drawable.neko_happy),
    contentDescription = null,   // dekoratif, bukan informasi
    modifier = Modifier
        .height(160.dp)           // sesuaikan per screen (160–200.dp)
        .graphicsLayer { scaleX = animatedScale; scaleY = animatedScale },
)
```

Entrance animation (spring scale):
```kotlin
var visible by remember { mutableStateOf(false) }
val scale by animateFloatAsState(
    targetValue = if (visible) 1f else 0.8f,
    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
)
LaunchedEffect(Unit) { visible = true }
```

---

## Character Brief (Jangan diubah)

Neko-chan adalah maskot NekoFinance. Karakter ini harus konsisten di semua
generasi — fur color, proporsi, mata, dan style tidak boleh berubah.

- **Species:** Kucing (cat), chibi / super-deformed proportions
- **Body shape:** Chubby, bulat, kepala besar (~60% dari total tinggi), kaki pendek gemuk
- **Fur color:** Amber golden `#F5A623`, belly/dada putih krem `#FFF8DC`
- **Eyes:** Sangat besar, bulat, putih bersih dengan pupil coklat gelap `#2D1A00`, outline hitam tebal — gaya "anime kawaii eyes"
- **Ears:** Segitiga kecil di atas kepala, bagian dalam pink `#FFB7C5`
- **Nose:** Titik kecil coklat gelap
- **Mouth:** Simple curve, bisa berubah per ekspresi
- **Tail:** Gemuk melingkar, warna sama dengan fur
- **Outline style:** Bold black outline, ketebalan konsisten (cel-shaded look)
- **Shading:** Flat color dengan highlight sederhana — bukan realistis, bukan 3D penuh
- **Overall vibe:** Warm, friendly, kawaii, tidak creepy, cocok untuk semua umur

---

## Base Prompt

Gunakan ini sebagai fondasi di setiap generasi:

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur (#F5A623), cream white belly, very large round anime-style eyes with
white sclera and dark brown pupils, small triangular ears with pink inner ear,
bold black outline, flat cel-shaded coloring with simple highlights,
warm and friendly expression, no text, transparent background,
digital illustration style, clean vector-like art
```

---

## Variabel: Pose

Pilih salah satu. Tambahkan ke base prompt.

### Standing neutral
```
standing upright, arms slightly away from body, facing forward
```

### Happy jump
```
jumping in the air with both arms raised up, legs slightly bent,
joyful energetic pose, small motion lines around body
```

### Sitting calm
```
sitting down with legs out in front, hands resting on lap,
relaxed and content pose
```

### Thinking / curious
```
tilting head to one side, one paw raised to cheek (thinking gesture),
slight question mark nearby, curious and pondering pose
```

### Celebrating arms up
```
both arms stretched up high in a "hooray" gesture,
tiny fists clenched in excitement, body leaning slightly forward
```

### Hugging a coin
```
hugging a large gold coin tightly with both arms,
coin has dollar sign or yen sign, eyes closed in contentment
```

### Pointing forward
```
one arm stretched forward pointing at viewer,
confident stance, slight lean forward
```

### Sleeping / resting
```
curled up in a ball, eyes closed as small curved lines (sleeping expression),
small "Zzz" letters floating above, peaceful pose
```

### Running
```
running pose, one leg forward one leg back, arms pumping,
small speed lines behind body
```

### Waving
```
one arm raised and waving at viewer, small friendly smile,
body turned slightly to the side
```

---

## Variabel: Expression (Mimik)

Tambahkan ke base prompt. Override ekspresi default dari pose jika perlu.

### Happy / senang
```
big happy smile, eyes curved into happy crescents (uWu style), rosy cheeks
```

### Very excited / sangat antusias
```
mouth open wide in a big grin showing small teeth,
eyes wide and sparkling with tiny star reflections in pupils, rosy cheeks
```

### Proud / bangga
```
small confident smile, eyes slightly narrowed in satisfaction,
chest puffed out slightly
```

### Curious / penasaran
```
mouth slightly open in an "o" shape, eyes extra wide and round,
head tilted to one side
```

### Surprised / kaget
```
mouth open wide in an "O", eyes extremely wide with highlight dots,
small sweat drop on forehead
```

### Sad / sedih
```
downturned mouth curve, teardrop in corner of one eye,
slightly drooped ears
```

### Shy / malu
```
half-closed eyes looking down or to the side,
both paws covering cheeks, strong rosy blush on cheeks
```

### Determined / semangat
```
eyebrows slightly furrowed in determination, small smile,
one fist raised in front of body
```

### Sleepy / mengantuk
```
eyes half-closed with heavy lids, small yawn mouth,
one paw near mouth
```

---

## Variabel: Accessories

Tambahkan satu atau lebih ke base prompt. Semua accessories harus berwarna
amber/gold agar selaras dengan color palette NekoFinance.

### Coin (koin emas)
```
holding a large shiny gold coin with both paws, coin has a star emblem
```

### Money bag (kantong uang)
```
holding a golden drawstring money bag with both paws
```

### Small crown (mahkota kecil)
```
wearing a small golden crown on top of head, tilted slightly
```

### Piggy bank (celengan)
```
sitting next to a round golden piggy bank, one paw resting on it
```

### Notebook (buku catatan)
```
holding a small open notebook in both paws, tiny pencil tucked behind one ear
```

### Credit card
```
holding up a credit card with one paw, card is golden yellow color
```

### Sparkle effects (efek sparkle)
```
surrounded by small 4-pointed star sparkles in gold (#FFE680) and amber (#F5A623),
various sizes 8-16px, scattered around the character
```

### Level badge
```
wearing a circular badge on chest that reads "LVL 5" in small bold text,
badge is amber with white text
```

### Scarf (syal)
```
wearing a cozy short scarf around neck, amber and cream stripes
```

### Graduation cap (toga)
```
wearing a small graduation cap (mortarboard) on head, cap is dark brown,
tassel hanging to one side
```

### Streak fire (api streak)
```
holding a small cartoon flame in one paw, flame is orange-red with a cute face
```

---

## Variabel: Context / Background

Pilih background yang sesuai dengan kebutuhan screen.

### Transparent (paling sering dipakai untuk in-app)
```
transparent background, isolated character
```

### Cream soft gradient
```
soft warm cream gradient background (#FEFAE0 to #FFF8DC),
very subtle vignette at edges, no hard borders
```

### Amber circle backdrop
```
sitting or standing inside a soft amber circle (#F5A623 at 20% opacity),
circle is slightly blurred and larger than the character
```

### Floating on coins
```
floating on a small pile of gold coins and gem stones,
coins scattered naturally below character
```

### Empty state minimal
```
standing on a thin ground line with small dots pattern below,
very minimal, clean white-cream background
```

---

## Style Modifiers (Tambahkan ke semua prompt)

Selalu sertakan modifier ini di akhir prompt untuk menjaga konsistensi:

```
, high quality, clean lines, no background noise, no watermark,
consistent character design, cute kawaii style, child-friendly,
warm color palette, amber and cream tones, flat illustration
```

---

## Negative Prompt (untuk Stable Diffusion / tools yang support)

```
realistic, 3d render, photograph, dark colors, scary, aggressive,
multiple characters, text overlay, logo, watermark, blurry, noisy,
photorealistic fur, anatomically realistic cat, adult content,
complex background, gradient mesh, overly detailed shading
```

---

## Ready-to-Use Prompts

Prompt lengkap siap pakai per screen. Copy-paste langsung.

---

### Onboarding Slide 1 — Welcome

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
standing upright arms slightly away from body facing forward,
big happy smile eyes curved into happy crescents rosy cheeks,
holding a large shiny gold coin with both paws,
surrounded by small 4-pointed star sparkles in gold and amber various sizes,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Onboarding Slide 2 — Track Expenses

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
tilting head to one side one paw raised to cheek thinking gesture curious and pondering pose,
holding a small open notebook in both paws tiny pencil tucked behind one ear,
surrounded by small 4-pointed star sparkles in gold and amber,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Onboarding Slide 3 — Gamification

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
both arms stretched up high in a hooray gesture tiny fists clenched in excitement body leaning slightly forward,
mouth open wide in a big grin showing small teeth eyes wide and sparkling with tiny star reflections in pupils rosy cheeks,
wearing a small golden crown on top of head tilted slightly,
surrounded by small 4-pointed star sparkles coins and confetti in gold and amber raining down,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Login Screen

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
sitting down with legs out in front hands resting on lap relaxed and content pose,
big happy smile eyes curved into happy crescents rosy cheeks,
soft warm cream gradient background,
surrounded by small 4-pointed star sparkles in gold and amber,
high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Home Empty State — No Transactions

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
tilting head to one side one paw raised to cheek curious and pondering pose,
mouth slightly open in an o shape eyes extra wide and round,
standing on a thin ground line very minimal clean white-cream background,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Accounts Empty State

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
sitting next to a round golden piggy bank one paw resting on it,
small confident smile eyes slightly narrowed in satisfaction chest puffed out slightly,
sitting on a thin ground line minimal background,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Add Account Screen

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
both arms stretched up high in a hooray gesture tiny fists clenched in excitement,
mouth open wide in a big grin rosy cheeks,
holding up a credit card with one paw card is golden yellow color,
surrounded by small 4-pointed star sparkles in gold and amber,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Gamification Hero

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
both arms stretched up high in a hooray gesture,
wearing a small golden crown on top of head tilted slightly,
wearing a circular badge on chest that reads LVL 5 in small bold text amber with white text,
surrounded by small 4-pointed star sparkles coins and confetti in gold and amber,
amber circle backdrop soft glow,
high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Profile / Logout Confirmation Dialog

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
waving one arm raised and waving at viewer small friendly smile body turned slightly to the side,
wearing a cozy short scarf around neck amber and cream stripes,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Streak Milestone — 7 Days

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
jumping in the air with both arms raised up legs slightly bent joyful energetic pose small motion lines around body,
holding a small cartoon flame in one paw flame is orange-red with a cute face,
eyebrows slightly furrowed in determination small smile one fist raised,
surrounded by small 4-pointed star sparkles and tiny flame sparks,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

### Streak Milestone — 30 Days

```
A cute kawaii chibi cat mascot named Neko-chan, chubby round body with a large head,
amber golden fur, cream white belly, very large round anime-style eyes with white sclera
and dark brown pupils, small triangular ears with pink inner ear, bold black outline,
flat cel-shaded coloring with simple highlights,
both arms stretched up high in a hooray gesture tiny fists clenched in excitement,
wearing a small golden crown on top of head tilted slightly,
holding a small cartoon flame in one paw,
mouth open wide in a big grin showing small teeth eyes wide and sparkling with tiny star reflections rosy cheeks,
coins and star sparkles raining down around character,
transparent background, high quality, clean lines, no watermark,
cute kawaii style, child-friendly, warm color palette, flat illustration
```

---

## Tips per Generator

### Midjourney
Tambahkan parameter di akhir:
```
--style cute --ar 1:1 --v 6
```
Untuk transparent background:
```
--no background
```

### DALL-E 3 (ChatGPT)
Tambahkan di awal prompt:
```
Generate a digital illustration with transparent background:
```
Minta iterasi dengan: "Keep the exact same character design but change only [POSE/EXPRESSION]"

### Adobe Firefly
Gunakan "Generative Fill" untuk swap pose tanpa mengubah karakter.
Style reference: upload salah satu hasil generate sebelumnya sebagai reference image.

### Stable Diffusion (dengan ControlPose)
- Gunakan OpenPose ControlNet untuk pose yang spesifik
- Gunakan IP-Adapter dengan reference image karakter pertama yang bagus
- Model rekomendasi: Anything V5, CounterfeitXL

### Konsistensi Antar Generasi
Untuk menjaga karakter tetap sama di semua pose:
1. Generate satu "master image" yang paling bagus dulu (standing neutral + happy)
2. Gunakan master image sebagai reference/seed di semua generasi berikutnya
3. Di Midjourney: gunakan `--cref [URL master image]` (character reference)
4. Di DALL-E: upload master image dan minta "same character, different pose"
