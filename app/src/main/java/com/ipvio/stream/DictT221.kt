package com.ipvio.stream

// T-221: translations of the update card at the top right (RefreshBadge.kt). Format as in DictT212:
// de ¦ en ¦ tr ¦ bs ¦ hr ¦ sr ¦ es ¦ fr ¦ it; the other languages in their own blocks (German key ¦ text).
// Written by the assistant; not yet checked by native speakers.

/** Registers the rows of T-221 and the columns for the other languages. Called once at app start (see Lang.kt). */
fun loadT221Texts() {
    I18nCore.load(DictT221)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("nl"), DictT221Nl)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("ar"), DictT221Ar)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("pl"), DictT221Pl)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("zh"), DictT221Zh)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("pt"), DictT221Pt)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("he"), DictT221He)
    I18nCore.loadColumn(I18nCore.CODES.indexOf("uk"), DictT221Uk)
}

val DictT221 = """
Playlist wird aktualisiert¦Updating playlist¦Oynatma listesi güncelleniyor¦Playlista se ažurira¦Playlista se ažurira¦Plejlista se ažurira¦Actualizando lista de reproducción¦Mise à jour de la playlist¦Aggiornamento della playlist
Playlist aktualisiert¦Playlist updated¦Oynatma listesi güncellendi¦Playlista ažurirana¦Playlista ažurirana¦Plejlista ažurirana¦Lista de reproducción actualizada¦Playlist mise à jour¦Playlist aggiornata
Nicht aktualisiert¦Not updated¦Güncellenmedi¦Nije ažurirano¦Nije ažurirano¦Nije ažurirano¦No actualizado¦Non mis à jour¦Non aggiornato
Alles aktuell¦All up to date¦Her şey güncel¦Sve je ažurno¦Sve je ažurno¦Sve je ažurno¦Todo al día¦Tout est à jour¦Tutto aggiornato
"""

val DictT221Nl = """
Playlist wird aktualisiert¦Afspeellijst wordt bijgewerkt
Playlist aktualisiert¦Afspeellijst bijgewerkt
Nicht aktualisiert¦Niet bijgewerkt
Alles aktuell¦Alles is bijgewerkt
"""

val DictT221Ar = """
Playlist wird aktualisiert¦جارٍ تحديث قائمة التشغيل
Playlist aktualisiert¦تم تحديث قائمة التشغيل
Nicht aktualisiert¦لم يتم التحديث
Alles aktuell¦كل شيء محدّث
"""

val DictT221Pl = """
Playlist wird aktualisiert¦Aktualizowanie playlisty
Playlist aktualisiert¦Playlista zaktualizowana
Nicht aktualisiert¦Nie zaktualizowano
Alles aktuell¦Wszystko aktualne
"""

val DictT221Zh = """
Playlist wird aktualisiert¦正在更新播放列表
Playlist aktualisiert¦播放列表已更新
Nicht aktualisiert¦未更新
Alles aktuell¦全部为最新
"""

val DictT221Pt = """
Playlist wird aktualisiert¦Atualizando lista de reprodução
Playlist aktualisiert¦Lista de reprodução atualizada
Nicht aktualisiert¦Não atualizado
Alles aktuell¦Tudo atualizado
"""

val DictT221He = """
Playlist wird aktualisiert¦מעדכן את רשימת ההשמעה
Playlist aktualisiert¦רשימת ההשמעה עודכנה
Nicht aktualisiert¦לא עודכן
Alles aktuell¦הכול מעודכן
"""

val DictT221Uk = """
Playlist wird aktualisiert¦Оновлення плейлиста
Playlist aktualisiert¦Плейлист оновлено
Nicht aktualisiert¦Не оновлено
Alles aktuell¦Усе актуально
"""
