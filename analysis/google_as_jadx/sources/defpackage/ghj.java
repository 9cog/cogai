package defpackage;
/* compiled from: PG */
/* renamed from: ghj  reason: default package */
/* loaded from: classes.dex */
public final class ghj extends aij {
    public ghj() {
        super(1, 5);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `appaction` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `title` TEXT, `key_words` TEXT, `deep_link` TEXT)");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `device_content` (`id` LONG, `uri` TEXT, `title` TEXT, `type` TEXT, `artist` TEXT, `album` TEXT, `metadata` TEXT, PRIMARY KEY(`id`))");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `entity_info` (`mid` TEXT NOT NULL, `entity_title` TEXT, `type` TEXT, PRIMARY KEY(`mid`))");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `chrome_tab` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `tab_text` TEXT)");
    }
}
