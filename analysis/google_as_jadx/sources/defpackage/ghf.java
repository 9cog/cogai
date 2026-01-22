package defpackage;
/* compiled from: PG */
/* renamed from: ghf  reason: default package */
/* loaded from: classes.dex */
public final class ghf extends aij {
    public ghf() {
        super(1, 2);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `appaction` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pkg_name` TEXT, `title` TEXT, `key_words` TEXT, `deep_link` TEXT)");
    }
}
