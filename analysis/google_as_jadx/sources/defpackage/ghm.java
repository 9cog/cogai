package defpackage;
/* compiled from: PG */
/* renamed from: ghm  reason: default package */
/* loaded from: classes.dex */
public final class ghm extends aij {
    public ghm() {
        super(37, 38);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE `app_info` ADD `foreground_usage_score` REAL NOT NULL DEFAULT 0");
    }
}
