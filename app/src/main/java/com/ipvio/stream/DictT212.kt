package com.ipvio.stream

// T-212b: translations of the style tab (Settings > Design and color > Style). Format as in DictT210: de ¦ en ¦ tr ¦ bs ¦ hr ¦ sr ¦ es ¦ fr ¦ it;
// the other languages in their own blocks (German key ¦ text). Background names follow the existing rows of "Tiefblau", "Graphit"
// and "OLED-Schwarz". Written by the assistant; not yet checked by native speakers.

/** Registers the rows of T-212 and the columns for the other languages. Called once at app start (see Lang.kt). */
fun loadT212Texts() {
    I18nCore.load(DictT212)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("nl"), DictT212Nl)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("ar"), DictT212Ar)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("pl"), DictT212Pl)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("zh"), DictT212Zh)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("pt"), DictT212Pt)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("he"), DictT212He)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("uk"), DictT212Uk)
}

val DictT212 = """
Stil¦Style¦Stil¦Stil¦Stil¦Stil¦Estilo¦Style¦Stile
Minimal¦Minimal¦Minimal¦Minimalno¦Minimalno¦Minimalno¦Minimalista¦Minimaliste¦Minimal
Modern dunkel¦Modern dark¦Modern koyu¦Moderno tamno¦Moderno tamno¦Moderno tamno¦Oscuro moderno¦Sombre moderne¦Scuro moderno
Kino¦Cinema¦Sinema¦Kino¦Kino¦Kino¦Cine¦Cinéma¦Cinema
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦Cinema night: near-black ground, menu with labels, calmer banner, wide preview.¦Sinema gecesi: neredeyse siyah zemin, yazılı menü, daha sakin afiş, geniş önizleme.¦Kino veče: gotovo crna podloga, meni s tekstom, mirniji baner, široki pregled.¦Kino večer: gotovo crna pozadina, izbornik s tekstom, mirniji banner, široki pregled.¦Kino veče: gotovo crna pozadina, meni sa tekstom, mirniji baner, široki pregled.¦Noche de cine: fondo casi negro, menú con texto, banner más pausado, vista previa ancha.¦Soirée cinéma : fond presque noir, menu avec texte, bannière plus calme, aperçu large.¦Serata cinema: sfondo quasi nero, menu con testo, banner più calmo, anteprima larga.
Der Standard: große Vorschau, Menü links, Tiefblau.¦The default: big preview, menu on the left, Deep blue.¦Varsayılan: büyük önizleme, menü solda, Koyu mavi.¦Standard: veliki pregled, meni lijevo, Tamnoplava.¦Zadano: veliki pregled, izbornik lijevo, Tamnoplava.¦Podrazumevano: veliki pregled, meni levo, Tamnoplava.¦El estándar: vista previa grande, menú a la izquierda, Azul profundo.¦Par défaut : grand aperçu, menu à gauche, Bleu profond.¦Predefinito: anteprima grande, menu a sinistra, Blu profondo.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦Calm: classic home screen, still banner, no trailer, Graphite.¦Sakin: klasik ana ekran, sabit afiş, fragman yok, Grafit.¦Mirno: klasični početni ekran, mirujući baner, bez trailera, Grafit.¦Mirno: klasični početni zaslon, mirujući banner, bez trailera, Grafit.¦Mirno: klasični početni ekran, nepomični baner, bez trejlera, Grafit.¦Tranquilo: inicio clásico, banner fijo, sin tráiler, Grafito.¦Calme : accueil classique, bannière fixe, sans bande-annonce, Graphite.¦Tranquillo: home classica, banner fisso, senza trailer, Grafite.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦Menu at the top, still images, wide preview, OLED black.¦Menü üstte, sahne görselleri, geniş önizleme, OLED siyahı.¦Meni gore, prizori, široki pregled, OLED crna.¦Izbornik gore, prizori, široki pregled, OLED crna.¦Meni gore, prizori, široki pregled, OLED crna.¦Menú arriba, imágenes de escena, vista previa ancha, Negro OLED.¦Menu en haut, images de scène, aperçu large, Noir OLED.¦Menu in alto, immagini di scena, anteprima larga, Nero OLED.
Ändert: {0}¦Changes: {0}¦Değişenler: {0}¦Mijenja: {0}¦Mijenja: {0}¦Menja: {0}¦Cambia: {0}¦Modifie : {0}¦Cambia: {0}
Dieser Stil ist eingestellt.¦This style is set.¦Bu stil ayarlı.¦Ovaj stil je postavljen.¦Ovaj stil je postavljen.¦Ovaj stil je podešen.¦Este estilo está activo.¦Ce style est actif.¦Questo stile è attivo.
Die Einstellungen der Startseite gelten für alle Profile.¦Home screen settings apply to all profiles.¦Ana ekran ayarları tüm profiller için geçerlidir.¦Postavke početnog ekrana važe za sve profile.¦Postavke početnog zaslona vrijede za sve profile.¦Podešavanja početnog ekrana važe za sve profile.¦Los ajustes de la pantalla de inicio se aplican a todos los perfiles.¦Les réglages de l'écran d'accueil s'appliquent à tous les profils.¦Le impostazioni della schermata iniziale valgono per tutti i profili.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦A style sets the layout, menu, home screen and background. Your color theme stays. You can still change each setting afterwards.¦Bir stil düzeni, menüyü, ana ekranı ve arka planı ayarlar. Renk teman kalır. Sonra her ayarı ayrı ayrı değiştirebilirsin.¦Stil postavlja raspored, meni, početni ekran i pozadinu. Tvoja tema boja ostaje. Poslije možeš svaku postavku promijeniti zasebno.¦Stil postavlja raspored, izbornik, početni zaslon i pozadinu. Tvoja tema boja ostaje. Poslije možeš svaku postavku promijeniti zasebno.¦Stil podešava raspored, meni, početni ekran i pozadinu. Tvoja tema boja ostaje. Posle možeš svako podešavanje da promeniš zasebno.¦Un estilo ajusta la disposición, el menú, la pantalla de inicio y el fondo. Tu tema de color se mantiene. Después puedes cambiar cada ajuste por separado.¦Un style règle la disposition, le menu, l'écran d'accueil et le fond. Ton thème de couleur reste. Ensuite, tu peux modifier chaque réglage séparément.¦Uno stile imposta layout, menu, schermata iniziale e sfondo. Il tuo tema colore resta. Dopo puoi cambiare ogni impostazione singolarmente.
Stil „{0}“ übernommen¦Style "{0}" applied¦"{0}" stili uygulandı¦Stil „{0}“ primijenjen¦Stil „{0}“ primijenjen¦Stil „{0}“ primenjen¦Estilo «{0}» aplicado¦Style « {0} » appliqué¦Stile «{0}» applicato
Kartenbild¦Card picture¦Kart görseli¦Slika kartice¦Slika kartice¦Slika kartice¦Imagen de la tarjeta¦Image de la carte¦Immagine della scheda
"""

val DictT212Nl = """
Stil¦Stijl
Minimal¦Minimaal
Modern dunkel¦Modern donker
Kino¦Cinema
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦Filmavond: bijna zwarte achtergrond, menu met tekst, rustigere banner, breed voorbeeld.
Der Standard: große Vorschau, Menü links, Tiefblau.¦Standaard: groot voorbeeld, menu links, Diepblauw.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦Rustig: klassiek startscherm, stilstaande banner, geen trailer, Grafiet.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦Menu bovenaan, scènebeelden, breed voorbeeld, OLED-zwart.
Ändert: {0}¦Wijzigt: {0}
Dieser Stil ist eingestellt.¦Deze stijl is ingesteld.
Die Einstellungen der Startseite gelten für alle Profile.¦De instellingen van het startscherm gelden voor alle profielen.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦Een stijl stelt indeling, menu, startscherm en achtergrond in. Je kleurthema blijft. Daarna kun je elke instelling apart wijzigen.
Stil „{0}“ übernommen¦Stijl „{0}” toegepast
Kartenbild¦Kaartafbeelding
"""

val DictT212Ar = """
Stil¦النمط
Minimal¦بسيط
Modern dunkel¦داكن عصري
Kino¦سينما
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦ليلة سينما: خلفية شبه سوداء، قائمة بالنصوص، لافتة أهدأ، معاينة عريضة.
Der Standard: große Vorschau, Menü links, Tiefblau.¦الافتراضي: معاينة كبيرة، القائمة على اليسار، أزرق داكن.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦هادئ: شاشة رئيسية كلاسيكية، لافتة ثابتة، بدون إعلان تشويقي، غرافيت.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦القائمة في الأعلى، صور المشاهد، معاينة عريضة، أسود OLED.
Ändert: {0}¦يغيّر: {0}
Dieser Stil ist eingestellt.¦هذا النمط مفعّل.
Die Einstellungen der Startseite gelten für alle Profile.¦إعدادات الشاشة الرئيسية تنطبق على جميع الملفات الشخصية.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦يضبط النمط التخطيط والقائمة والشاشة الرئيسية والخلفية. تبقى سمة الألوان كما هي. بعد ذلك يمكنك تغيير كل إعداد على حدة.
Stil „{0}“ übernommen¦تم تطبيق النمط «{0}»
Kartenbild¦صورة البطاقة
"""

val DictT212Pl = """
Stil¦Styl
Minimal¦Minimalistyczny
Modern dunkel¦Nowoczesny ciemny
Kino¦Kino
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦Wieczór kinowy: niemal czarne tło, menu z tekstem, spokojniejszy baner, szeroki podgląd.
Der Standard: große Vorschau, Menü links, Tiefblau.¦Domyślny: duży podgląd, menu po lewej, Głęboki błękit.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦Spokojny: klasyczny ekran główny, nieruchomy baner, bez zwiastuna, Grafit.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦Menu u góry, kadry, szeroki podgląd, Czerń OLED.
Ändert: {0}¦Zmienia: {0}
Dieser Stil ist eingestellt.¦Ten styl jest ustawiony.
Die Einstellungen der Startseite gelten für alle Profile.¦Ustawienia ekranu głównego obowiązują we wszystkich profilach.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦Styl ustawia układ, menu, ekran główny i tło. Twój motyw kolorów zostaje. Potem możesz zmienić każde ustawienie osobno.
Stil „{0}“ übernommen¦Zastosowano styl „{0}”
Kartenbild¦Obraz karty
"""

val DictT212Zh = """
Stil¦风格
Minimal¦极简
Modern dunkel¦现代深色
Kino¦影院
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦影院之夜：近黑背景，带文字的菜单，更舒缓的横幅，宽预览。
Der Standard: große Vorschau, Menü links, Tiefblau.¦默认：大预览，菜单在左侧，深蓝。
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦安静：经典首页，静止横幅，无预告片，石墨。
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦菜单在顶部，静态图，宽预览，OLED 黑。
Ändert: {0}¦将更改：{0}
Dieser Stil ist eingestellt.¦已设置此风格。
Die Einstellungen der Startseite gelten für alle Profile.¦首页设置适用于所有个人资料。
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦风格会设置布局、菜单、首页和背景。你的颜色主题保持不变。之后你可以单独更改每项设置。
Stil „{0}“ übernommen¦已应用风格“{0}”
Kartenbild¦卡片图片
"""

val DictT212Pt = """
Stil¦Estilo
Minimal¦Minimalista
Modern dunkel¦Escuro moderno
Kino¦Cinema
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦Noite de cinema: fundo quase preto, menu com texto, banner mais calmo, pré-visualização larga.
Der Standard: große Vorschau, Menü links, Tiefblau.¦O padrão: pré-visualização grande, menu à esquerda, Azul profundo.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦Calmo: tela inicial clássica, banner fixo, sem trailer, Grafite.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦Menu no topo, imagens de cena, pré-visualização larga, Preto OLED.
Ändert: {0}¦Altera: {0}
Dieser Stil ist eingestellt.¦Este estilo está ativo.
Die Einstellungen der Startseite gelten für alle Profile.¦As configurações da tela inicial valem para todos os perfis.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦Um estilo define o layout, o menu, a tela inicial e o fundo. Seu tema de cores continua. Depois você pode mudar cada configuração separadamente.
Stil „{0}“ übernommen¦Estilo "{0}" aplicado
Kartenbild¦Imagem do cartão
"""

val DictT212He = """
Stil¦סגנון
Minimal¦מינימלי
Modern dunkel¦כהה מודרני
Kino¦קולנוע
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦ערב קולנוע: רקע כמעט שחור, תפריט עם טקסט, באנר רגוע יותר, תצוגה מקדימה רחבה.
Der Standard: große Vorschau, Menü links, Tiefblau.¦ברירת המחדל: תצוגה מקדימה גדולה, תפריט משמאל, כחול עמוק.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦רגוע: מסך בית קלאסי, באנר קבוע, בלי טריילר, גרפיט.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦תפריט למעלה, תמונות סצנה, תצוגה מקדימה רחבה, שחור OLED.
Ändert: {0}¦משנה: {0}
Dieser Stil ist eingestellt.¦הסגנון הזה מוגדר.
Die Einstellungen der Startseite gelten für alle Profile.¦הגדרות מסך הבית חלות על כל הפרופילים.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦סגנון קובע את הפריסה, התפריט, מסך הבית והרקע. ערכת הצבעים שלך נשארת. אחר כך אפשר לשנות כל הגדרה בנפרד.
Stil „{0}“ übernommen¦הסגנון "{0}" הוחל
Kartenbild¦תמונת כרטיס
"""

val DictT212Uk = """
Stil¦Стиль
Minimal¦Мінімалістичний
Modern dunkel¦Сучасний темний
Kino¦Кіно
Kino-Abend: nahezu schwarzer Grund, Menü mit Text, ruhiger Banner, breite Vorschau.¦Кіно-вечір: майже чорне тло, меню з текстом, спокійніший банер, широкий перегляд.
Der Standard: große Vorschau, Menü links, Tiefblau.¦Типовий: великий попередній перегляд, меню ліворуч, Темно-синій.
Ruhig: klassische Startseite, stehendes Banner, ohne Trailer, Graphit.¦Спокійний: класичний головний екран, нерухомий банер, без трейлера, Графіт.
Menü oben, Szenenbilder, breite Vorschau, OLED-Schwarz.¦Меню вгорі, кадри зі сцен, широкий перегляд, OLED-чорний.
Ändert: {0}¦Змінює: {0}
Dieser Stil ist eingestellt.¦Цей стиль встановлено.
Die Einstellungen der Startseite gelten für alle Profile.¦Налаштування головного екрана діють для всіх профілів.
Ein Stil stellt Anordnung, Menü, Startseite und Hintergrund ein. Dein Farbthema bleibt. Danach kannst du alles einzeln ändern.¦Стиль задає розташування, меню, головний екран і фон. Колірна тема залишається. Потім кожне налаштування можна змінити окремо.
Stil „{0}“ übernommen¦Стиль «{0}» застосовано
Kartenbild¦Зображення картки
"""
