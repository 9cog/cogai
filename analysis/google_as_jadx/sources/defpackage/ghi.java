package defpackage;
/* compiled from: PG */
/* renamed from: ghi  reason: default package */
/* loaded from: classes.dex */
public final class ghi extends aij {
    public ghi() {
        super(4, 5);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `chrome_tab` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `tab_text` TEXT)");
    }
}
